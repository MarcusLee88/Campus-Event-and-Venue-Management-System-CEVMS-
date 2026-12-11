package edu.apu.cevms;

import java.io.IOException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

/** Saves all related records as one atomic text snapshot. */
public class TextStore {
    private final Path path;
    private final List<Record> records = new ArrayList<>();
    public TextStore(Path path) throws IOException { this.path=path; load(); }
    private static String encode(String s) { return URLEncoder.encode(s, StandardCharsets.UTF_8); }
    private static String decode(String s) { return URLDecoder.decode(s, StandardCharsets.UTF_8); }
    private void load() throws IOException {
        if (!Files.exists(path)) return;
        for (String line : Files.readAllLines(path, StandardCharsets.UTF_8)) {
            if (line.isBlank() || line.startsWith("#")) continue;
            // The starter file may use visible \\t separators; saves use real tabs.
            String[] parts=line.replace("\\t", "\t").split("\\t",-1);
            if(parts.length<2) throw new IOException("Invalid data line in " + path);
            Record row=new Record(parts[0],parts[1]);
            for(int i=2;i<parts.length;i++) { int at=parts[i].indexOf('='); if(at<1) throw new IOException("Invalid field in " + path); row.set(parts[i].substring(0,at),decode(parts[i].substring(at+1))); }
            records.add(row);
        }
    }
    public synchronized List<Record> all(String type) { List<Record> result=new ArrayList<>(); for(Record r:records) if(r.type().equals(type)) result.add(r); return result; }
    public synchronized Record find(String type,String id) { for(Record r:records) if(r.type().equals(type) && r.id().equals(id)) return r; throw new IllegalArgumentException(type+" record not found: "+id); }
    public synchronized void add(Record row) { records.add(row); }
    public synchronized void save() throws IOException {
        Files.createDirectories(path.toAbsolutePath().getParent());
        List<String> lines=new ArrayList<>(); lines.add("# CEVMS text data | type<TAB>id<TAB>field=value | UTF-8 URL-encoded values");
        for(Record r:records) { StringBuilder line=new StringBuilder(r.type()).append('\t').append(r.id()); r.fields().forEach((k,v)->line.append('\t').append(k).append('=').append(encode(v))); lines.add(line.toString()); }
        Path temp=Files.createTempFile(path.toAbsolutePath().getParent(),"cevms-",".tmp");
        try { Files.write(temp,lines,StandardCharsets.UTF_8); try { Files.move(temp,path,StandardCopyOption.ATOMIC_MOVE,StandardCopyOption.REPLACE_EXISTING); } catch(AtomicMoveNotSupportedException e) { Files.move(temp,path,StandardCopyOption.REPLACE_EXISTING); } }
        finally { Files.deleteIfExists(temp); }
    }
}

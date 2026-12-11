package edu.apu.cevms.auth;

import edu.apu.cevms.*;
import edu.apu.cevms.Record;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.*;

/** Shared sign-in, account creation, and profile logic for all roles. */
public final class AuthenticationService extends SharedDataService {
    public AuthenticationService(SharedDataService shared) { super(shared); }
    private static String hash(char[] password,String salt) {
        try { PBEKeySpec spec=new PBEKeySpec(password,Base64.getDecoder().decode(salt),120000,256); byte[] bytes=SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded(); spec.clearPassword(); return Base64.getEncoder().encodeToString(bytes); }
        catch(Exception e) { throw new IllegalStateException("Password hashing failed",e); }
    }
    public synchronized Record createUser(String name,String email,char[] password,Role role) throws IOException {
        if(!needsFirstManager()) role(Role.EVENT_MANAGER);
        else if(role!=Role.EVENT_MANAGER) throw new IllegalStateException("First account must be an Event Manager");
        return newUser(name,email,password,role);
    }
    public synchronized Record signup(String name,String email,char[] password) throws IOException { if(needsFirstManager()) throw new IllegalStateException("Create the first Event Manager first"); return newUser(name,email,password,Role.PARTICIPANT); }
    private Record newUser(String name,String email,char[] password,Role role) throws IOException {
        name=required(name,"Name"); email=required(email,"Email").toLowerCase(Locale.ROOT);
        if(password.length<8) throw new IllegalArgumentException("Password needs at least 8 characters");
        for(Record r:all("user")) if(r.get("email").equals(email)) throw new IllegalArgumentException("Email already exists");
        byte[] salt=new byte[16]; new SecureRandom().nextBytes(salt); String saltText=Base64.getEncoder().encodeToString(salt);
        Record r=new Record("user").set("name",name).set("email",email).set("phone","").set("role",role.name()).set("active",true).set("salt",saltText).set("hash",hash(password,saltText));
        store.add(r); save(); Arrays.fill(password,'\0'); return r;
    }
    public synchronized Account login(String email,char[] password) {
        for(Record r:all("user")) if(r.get("email").equalsIgnoreCase(email.trim()) && r.get("active").equals("true") && r.get("hash").equals(hash(password,r.get("salt")))) { Arrays.fill(password,'\0'); setCurrent(Account.from(r)); return current(); }
        Arrays.fill(password,'\0'); throw new IllegalArgumentException("Invalid email, password, or inactive account");
    }
    public synchronized void profile(String name,String phone) throws IOException { if(current()==null) throw new IllegalStateException("Sign in first"); current().data().set("name",required(name,"Name")).set("phone",phone.trim()); save(); }
}

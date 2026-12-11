# CEVMS ID guide

Each line in `data/cevms.txt` begins with `type`, then its unique `id`, then fields. A new `Record` receives a UUID automatically. IDs connect records in the same text file. The tables show the ID in the first column.

| Record type | What its ID identifies | Where that ID is used |
| --- | --- | --- |
| `user` | One account | `event.organiser`, `request.organiser`, `registration.participant`, `payment.participant`, `feedback.participant`. |
| `category` | One event category | `event.category`; organisers enter it in the event form. |
| `policy` | One capacity/refund policy | `event.policy`; organisers enter it in the event form. |
| `venue` | One venue | `request.venue` and `event.venue`; organisers use it to request a venue. |
| `event` | One event proposal | `request.event`, `registration.event`, `update.event`, `feedback.event`; several event actions ask for it. |
| `request` | One venue booking request | Venue Officers use it to approve or reject the request. |
| `registration` | One participant's registration | `payment.registration` and `refund.registration`; withdrawal, payment submission, and attendance use it. |
| `payment` | One submitted payment reference | Finance Officers use it to verify or reject a payment. |
| `refund` | One queued refund | Finance Officers use it to mark a refund paid or rejected. |
| `update` | One organiser message | Shown in the Updates table; no other record points to this ID. |
| `feedback` | One rating and comment | Shown in the Feedback table; no other record points to this ID. |

The eight-character `registration.confirmation` is a confirmation code, not a record ID. `payment.reference` is the reference the participant enters when submitting payment.

If you rename an ID manually, rename every matching reference listed above at the same time. Keep IDs unique within each record type. Back up `cevms.txt`, close the app, edit the file, then reopen the app so it reloads the changed IDs.

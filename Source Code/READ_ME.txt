Project Set-up Guide and Manual (English)

---------------------------------------------------------------------------------------------------------------------------------

This project includes in the Source Code folder:

A Node.js + Express backend (user-registration-api)


An Android Studio Java app (PatrolApp)


A SQLite 3 database (Testdb1.db, as a back-up)


---------------------------------------------------------------------------------------------------------------------------------

Place the two main folders (java app and api) in your desired location

1. Install Node.js

Download from: https://nodejs.org

Verify installation by running in Command Prompt: node -v npm -v


2. Install DB Browser for SQLite

Download from: https://sqlitebrowser.org

Used to view/edit the myproject.db file.


3. Install Android Studio

Download: https://developer.android.com/studio

During install, include:

Android SDK

Emulator (AVD)

Java SDK (if prompted)

---------------------------------------------------------------------------------------------------------------------------------

Backend Setup (Node.js + SQLite)

Step 1: Open Command Prompt

Navigate to where you saved the Node.js backend folder:

ex.
cd "C:\Users\<YourName>\Documents\backEnd\user-registration-api"

Step 2: Install Required Packages

npm install


If you get errors like Cannot find module 'cors', install it manually:

npm install cors
npm install express
npm install sqlite3
npm install bcryptjs


Step 3: Run the Server
node app.js

You should see:
Server running at http://0.0.0.0:3000
Connected to SQLite database.

---------------------------------------------------------------------------------------------------------------------------------
 Android App Setup

Step 1: Open in Android Studio

Launch Android Studio

Click Open

Navigate to where you saved the android studio project:

ex.
C:\Users\<YourName>\Documents\frontEnd\android-app


IMPORTANT!!!

Step 2: This version of the app is designed to be used/tested via the android studio emulator 
If you want to test it on a mobile device via wired connection you MUST update the ip used by the app from http://10.0.2.2:3000/api/.....(the default for the android emulator) to http://192.168.x.x:3000/api/.....

Step 3: Run the app 


---------------------------------------------------------------------------------------------------------------------------------

Know Issues:

1) When using the map the app zooms in on the users location, on a mobile device this is fine but when using the emulator the user will need to create a route via the andoid studio emulator function for the feature to work.

2) Sometime the checkpoint markers don't appear on the map, that can be fixed most of the time by restarting the emulator or in some cases android studio. This issue with the emulator is still unresolved.


---------------------------------------------------------------------------------------------------------------------------------


USER MANUAL

1) Account Log-in
For the purposes of this project an account has already been created: 
Full Name: College Tester
Email: tester@gmail.com
Password: tester1234

Fullname and password used for Login

(if you wish to create a new account it will not have any routes assigned by default)


2) The emergency call button calls the "Central offices"
 (only makes the call if used on mobile , on emulator the call is just simulated)

  The Account Details button shows the Full Name. Email and User ID of the current user.

3) The Current Route:
   The map displays the current route (might require zooming in if route from emulator isn't set)
   Tapping on any of the checkpoints opens a pop up with a field for user notes, upon completion the date/time and status of the checkpoint are displayed.

4) Closing the app while logged in won't require a subsequent login to access the app again, unless you logout first.


IMPORTANT!!!
THIS PROJECT DOES NOT CONTAIN AN INTERFACE FOR CREATING AND ASSIGNING ROUTES TO USERS (it was not part of the project).

5) In case you want to create your own Route for another account you will need to use the database Browser to create a new route with the correct user_id of the new account and create each checkpoint individually using the correct route_id, checkpoint_order, description, Lat and Lng.

6) To set a route as inactive you will once again need to change it's status from the database browser.



=======================================================================================================================================================================

Οδηγός Εγκατάστασης και Χρήσης Εφαρμογής (Ελληνικά)

---------------------------------------------------------------------------------------------------------------------------------

Αυτή η εργασία περιλαμβάνει στον φάκελο Source Code:


Ένα Node.js + Express backend (user-registration-api)


Μια εφαρμογή Android Studio σε Java (PatrolApp)


Μια βάση δεδομένων SQLite 3 (Testdb1.db, ως back-up)


---------------------------------------------------------------------------------------------------------------------------------


Τοποθετήστε τους δύο κύριους φακέλους (java app και api) στην τοποθεσία της επιλογής σας


1)Εγκατάσταση Node.js

Κατεβάστε από: https://nodejs.org

Επαληθεύστε την εγκατάσταση εκτελώντας στο Command Prompt: node -v npm -v


2)Εγκατάσταση DB Browser for SQLite

Κατεβάστε από: https://sqlitebrowser.org

Χρησιμοποιείται για να δείτε/επεξεργαστείτε το αρχείο myproject.db.


3)Εγκατάσταση Android Studio

Κατεβάστε από: https://developer.android.com/studio

Κατά την εγκατάσταση, συμπεριλάβετε:

   Android SDK

   Emulator (AVD)

   Java SDK (αν ζητηθεί)

---------------------------------------------------------------------------------------------------------------------------------

Ρύθμιση Backend (Node.js + SQLite)


Βήμα 1: Ανοίξτε το Command Prompt

Μεταβείτε στον φάκελο όπου αποθηκεύσατε το backend του Node.js:

π.χ.
cd "C:\Users<YourName>\Documents\backEnd\user-registration-api"

Βήμα 2: Εγκατάσταση Απαραίτητων Πακέτων

npm install

Αν εμφανιστούν σφάλματα όπως Cannot find module 'cors', εγκαταστήστε το χειροκίνητα:

npm install cors
npm install express
npm install sqlite3
npm install bcryptjs

Βήμα 3: Εκτέλεση του Server
node app.js

Θα πρέπει να δείτε:
Server running at http://0.0.0.0:3000
Connected to SQLite database.

---------------------------------------------------------------------------------------------------------------------------------


Ρύθμιση Εφαρμογής Android

Βήμα 1: Άνοιγμα στο Android Studio

Εκκινήστε το Android Studio

Κάντε κλικ στο Open

Μεταβείτε στον φάκελο όπου αποθηκεύσατε το έργο android studio:

π.χ.
C:\Users<YourName>\Documents\frontEnd\android-app

ΣΗΜΑΝΤΙΚΟ!!!

Βήμα 2: Αυτή η έκδοση της εφαρμογής είναι σχεδιασμένη να χρησιμοποιείται/δοκιμάζεται μέσω του emulator του android studio
Αν θέλετε να τη δοκιμάσετε σε κινητή συσκευή μέσω ενσύρματης σύνδεσης, ΠΡΕΠΕΙ να αλλάξετε την ip που χρησιμοποιεί η εφαρμογή από http://10.0.2.2:3000/api/..... (η προεπιλογή για τον emulator) σε http://192.168.x.x:3000/api/.....

Βήμα 3: Εκτέλεση της εφαρμογής

---------------------------------------------------------------------------------------------------------------------------------

Γνωστά Προβλήματα:

Κατά τη χρήση του χάρτη, η εφαρμογή κάνει zoom στην τοποθεσία του χρήστη. Σε κινητή συσκευή αυτό λειτουργεί σωστά, αλλά στον emulator απαιτείται δημιουργία διαδρομής μέσω της λειτουργίας του emulator στο android studio για να λειτουργήσει η δυνατότητα.

Κάποιες φορές τα checkpoint markers δεν εμφανίζονται στον χάρτη. Αυτό συνήθως διορθώνεται με επανεκκίνηση του emulator ή, σε ορισμένες περιπτώσεις, του android studio. Το πρόβλημα αυτό με τον emulator παραμένει άλυτο.

---------------------------------------------------------------------------------------------------------------------------------

ΧΕΙΡΟΚΙΝΗΤΟ ΕΓΧΕΙΡΙΔΙΟ ΧΡΗΣΤΗ

Σύνδεση Λογαριασμού
Για τους σκοπούς αυτού του έργου έχει ήδη δημιουργηθεί λογαριασμός:
Full Name: College Tester
Email: tester@gmail.com
Password: tester1234

Το ονοματεπώνυμο και ο κωδικός χρησιμοποιούνται για σύνδεση

(αν επιθυμείτε να δημιουργήσετε νέο λογαριασμό, δεν θα έχει διαδρομές προεπιλεγμένες)

Το κουμπί έκτακτης κλήσης καλεί τα "Κεντρικά γραφεία"
(πραγματοποιεί την κλήση μόνο σε κινητή συσκευή, στον emulator η κλήση είναι προσομοιωμένη)

Το κουμπί Account Details εμφανίζει το Ονοματεπώνυμο, Email και User ID του τρέχοντος χρήστη.

Η Τρέχουσα Διαδρομή:
Ο χάρτης εμφανίζει την τρέχουσα διαδρομή (ενδέχεται να απαιτεί zoom αν δεν έχει οριστεί διαδρομή στον emulator)
Πατώντας σε κάποιο από τα checkpoints ανοίγει παράθυρο με πεδίο για σημειώσεις του χρήστη. Μετά την ολοκλήρωση, εμφανίζεται η ημερομηνία/ώρα και η κατάσταση του checkpoint.

Κλείνοντας την εφαρμογή ενώ είστε συνδεδεμένοι, δεν απαιτείται εκ νέου σύνδεση κατά την επόμενη εκκίνηση — εκτός αν κάνετε logout πρώτα.

ΣΗΜΑΝΤΙΚΟ!!!
ΑΥΤΗ Η ΕΡΓΑΣΙΑ ΔΕΝ ΠΕΡΙΛΑΜΒΑΝΕΙ ΔΙΕΠΑΦΗ ΓΙΑ ΤΗ ΔΗΜΙΟΥΡΓΙΑ ΚΑΙ ΑΝΑΘΕΣΗ ΔΙΑΔΡΟΜΩΝ ΣΕ ΧΡΗΣΤΕΣ (δεν ήταν μέρος του έργου).

Σε περίπτωση που θέλετε να δημιουργήσετε τη δική σας Διαδρομή για άλλον λογαριασμό, θα χρειαστεί να χρησιμοποιήσετε το Database Browser για να δημιουργήσετε μια νέα διαδρομή με το σωστό user_id του νέου λογαριασμού και να δημιουργήσετε κάθε checkpoint μεμονωμένα, χρησιμοποιώντας το σωστό route_id, checkpoint_order, description, Lat και Lng.

Για να ορίσετε μια διαδρομή ως ανενεργή, θα πρέπει και πάλι να αλλάξετε την κατάστασή της μέσα από το database browser.

=======================================================================================================================================================================
package devliving.online.securedpreferencestore;

import android.content.SharedPreferences;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DefaultRecoveryHandler extends RecoveryHandler {
    @Override // devliving.online.securedpreferencestore.RecoveryHandler
    protected boolean recover(Exception e, KeyStore keyStore, List<String> keyAliases, SharedPreferences preferences) {
        Logger.m46e(e);
        try {
            clearKeyStore(keyStore, keyAliases);
            clearPreferences(preferences);
            return true;
        } catch (KeyStoreException e1) {
            Logger.m46e(e1);
            return false;
        }
    }
}

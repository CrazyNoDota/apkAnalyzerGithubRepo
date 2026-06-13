package p067R2;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.FileSystemException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileTime;
import p003A2.AbstractC0011i;
import p024G0.C0214f;

/* JADX INFO: renamed from: R2.j */
/* JADX INFO: loaded from: classes.dex */
public final class C0689j extends C0688i {
    /* JADX INFO: renamed from: g */
    public static Long m1301g(FileTime fileTime) {
        long millis = fileTime.toMillis();
        Long lValueOf = Long.valueOf(millis);
        if (millis != 0) {
            return lValueOf;
        }
        return null;
    }

    @Override // p067R2.C0688i, p067R2.AbstractC0685f
    /* JADX INFO: renamed from: b */
    public final C0684e mo1292b(C0691l c0691l) {
        AbstractC0011i.m26e(c0691l, "path");
        Path pathM1307f = c0691l.m1307f();
        try {
            BasicFileAttributes attributes = Files.readAttributes(pathM1307f, (Class<BasicFileAttributes>) BasicFileAttributes.class, LinkOption.NOFOLLOW_LINKS);
            Path symbolicLink = attributes.isSymbolicLink() ? Files.readSymbolicLink(pathM1307f) : null;
            boolean zIsRegularFile = attributes.isRegularFile();
            boolean zIsDirectory = attributes.isDirectory();
            if (symbolicLink != null) {
                String str = C0691l.f1661g;
                C0214f.m613k(symbolicLink.toString(), false);
            }
            Long lValueOf = Long.valueOf(attributes.size());
            FileTime fileTimeCreationTime = attributes.creationTime();
            Long lM1301g = fileTimeCreationTime != null ? m1301g(fileTimeCreationTime) : null;
            FileTime fileTimeLastModifiedTime = attributes.lastModifiedTime();
            Long lM1301g2 = fileTimeLastModifiedTime != null ? m1301g(fileTimeLastModifiedTime) : null;
            FileTime fileTimeLastAccessTime = attributes.lastAccessTime();
            return new C0684e(zIsRegularFile, zIsDirectory, lValueOf, lM1301g, lM1301g2, fileTimeLastAccessTime != null ? m1301g(fileTimeLastAccessTime) : null);
        } catch (NoSuchFileException | FileSystemException unused) {
            return null;
        }
    }

    @Override // p067R2.C0688i
    /* JADX INFO: renamed from: c */
    public final void mo1297c(C0691l c0691l, C0691l c0691l2) throws IOException {
        AbstractC0011i.m26e(c0691l2, "target");
        try {
            Files.move(c0691l.m1307f(), c0691l2.m1307f(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
        } catch (UnsupportedOperationException unused) {
            throw new IOException("atomic move not supported");
        } catch (NoSuchFileException e) {
            throw new FileNotFoundException(e.getMessage());
        }
    }

    @Override // p067R2.C0688i
    public final String toString() {
        return "NioSystemFileSystem";
    }
}

package club.minnced.discord.jdave.ffi;

import static club.minnced.discord.jdave.ffi.LibDave.*;
import static club.minnced.discord.jdave.ffi.NativeUtils.toSizeT;
import static java.lang.foreign.ValueLayout.*;

import java.lang.foreign.FunctionDescriptor;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;
import java.lang.invoke.MethodHandle;
import org.checkerframework.checker.handles.qual.Signature;
import org.jspecify.annotations.NonNull;

public class LibDaveEncryptorBinding {
    static final @Signature("()MemorySegment") MethodHandle daveEncryptorCreate;
    static final @Signature("(MemorySegment)void") MethodHandle daveEncryptorDestroy;
    static final @Signature("(MemorySegment,MemorySegment)void") MethodHandle daveEncryptorSetKeyRatchet;
    static final @Signature("(MemorySegment,boolean)void") MethodHandle daveEncryptorSetPassthroughMode;
    static final @Signature("(MemorySegment)short") MethodHandle daveEncryptorGetProtocolVersion;
    static final @Signature({
        "(MemorySegment,int,int)int",
        "(MemorySegment,int,int)long",
        "(MemorySegment,int,long)int",
        "(MemorySegment,int,long)long"
    }) MethodHandle daveEncryptorGetMaxCiphertextByteSize;
    static final @Signature({
        "(MemorySegment,int,int,MemorySegment,int,MemorySegment,int,MemorySegment)int",
        "(MemorySegment,int,int,MemorySegment,int,MemorySegment,long,MemorySegment)int",
        "(MemorySegment,int,int,MemorySegment,long,MemorySegment,int,MemorySegment)int",
        "(MemorySegment,int,int,MemorySegment,long,MemorySegment,long,MemorySegment)int"
    }) MethodHandle daveEncryptorEncrypt;
    static final @Signature("(MemorySegment,int,int)void") MethodHandle daveEncryptorAssignSsrcToCodec;

    static {
        try {
            // DAVEEncryptorHandle daveEncryptorCreate(void);
            daveEncryptorCreate = LINKER.downcallHandle(
                    SYMBOL_LOOKUP.find("daveEncryptorCreate").orElseThrow(), FunctionDescriptor.of(ADDRESS));

            // void daveEncryptorDestroy(DAVEEncryptorHandle encryptor);
            daveEncryptorDestroy = LINKER.downcallHandle(
                    SYMBOL_LOOKUP.find("daveEncryptorDestroy").orElseThrow(), FunctionDescriptor.ofVoid(ADDRESS));

            // void daveEncryptorSetKeyRatchet(DAVEEncryptorHandle encryptor, DAVEKeyRatchetHandle keyRatchet);
            daveEncryptorSetKeyRatchet = LINKER.downcallHandle(
                    SYMBOL_LOOKUP.find("daveEncryptorSetKeyRatchet").orElseThrow(),
                    FunctionDescriptor.ofVoid(ADDRESS, ADDRESS));

            // void daveEncryptorSetPassthroughMode(DAVEEncryptorHandle encryptor, bool passthroughMode);
            daveEncryptorSetPassthroughMode = LINKER.downcallHandle(
                    SYMBOL_LOOKUP.find("daveEncryptorSetPassthroughMode").orElseThrow(),
                    FunctionDescriptor.ofVoid(ADDRESS, JAVA_BOOLEAN));

            // uint16_t daveEncryptorGetProtocolVersion(DAVEEncryptorHandle encryptor);
            daveEncryptorGetProtocolVersion = LINKER.downcallHandle(
                    SYMBOL_LOOKUP.find("daveEncryptorGetProtocolVersion").orElseThrow(),
                    FunctionDescriptor.of(ValueLayout.JAVA_SHORT, ADDRESS));

            // size_t daveEncryptorGetMaxCiphertextByteSize(DAVEEncryptorHandle encryptor, DAVEMediaType mediaType,
            // size_t frameSize);
            daveEncryptorGetMaxCiphertextByteSize = LINKER.downcallHandle(
                    SYMBOL_LOOKUP.find("daveEncryptorGetMaxCiphertextByteSize").orElseThrow(),
                    FunctionDescriptor.of(C_SIZE, ADDRESS, JAVA_INT, C_SIZE));

            // DAVEEncryptorResultCode daveEncryptorEncrypt(DAVEEncryptorHandle encryptor, DAVEMediaType mediaType,
            // uint32_t ssrc, const uint8_t* frame, size_t frameLength, uint8_t* encryptedFrame, size_t
            // encryptedFrameCapacity, size_t* bytesWritten);
            daveEncryptorEncrypt = LINKER.downcallHandle(
                    SYMBOL_LOOKUP.find("daveEncryptorEncrypt").orElseThrow(),
                    FunctionDescriptor.of(
                            JAVA_INT,
                            ADDRESS,
                            JAVA_INT,
                            JAVA_INT,
                            ADDRESS,
                            C_SIZE,
                            ADDRESS,
                            C_SIZE,
                            ADDRESS.withTargetLayout(C_SIZE)));

            // void daveEncryptorAssignSsrcToCodec(DAVEEncryptorHandle encryptor, uint32_t ssrc, DAVECodec codecType);
            daveEncryptorAssignSsrcToCodec = LINKER.downcallHandle(
                    SYMBOL_LOOKUP.find("daveEncryptorAssignSsrcToCodec").orElseThrow(),
                    FunctionDescriptor.ofVoid(ADDRESS, JAVA_INT, JAVA_INT));
        } catch (Throwable e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    @NonNull
    public static MemorySegment createEncryptor() {
        try {
            return (MemorySegment) daveEncryptorCreate.invoke();
        } catch (Throwable e) {
            throw new LibDaveBindingException(e);
        }
    }

    public static void destroyEncryptor(@NonNull MemorySegment encryptor) {
        try {
            daveEncryptorDestroy.invoke(encryptor);
        } catch (Throwable e) {
            throw new LibDaveBindingException(e);
        }
    }

    public static void setKeyRatchet(@NonNull MemorySegment encryptor, @NonNull MemorySegment keyRatchet) {
        try {
            daveEncryptorSetKeyRatchet.invoke(encryptor, keyRatchet);
        } catch (Throwable e) {
            throw new LibDaveBindingException(e);
        }
    }

    public static void setPassthroughMode(@NonNull MemorySegment encryptor, boolean passthroughMode) {
        try {
            daveEncryptorSetPassthroughMode.invoke(encryptor, passthroughMode);
        } catch (Throwable e) {
            throw new LibDaveBindingException(e);
        }
    }

    public static short getProtocolVersion(@NonNull MemorySegment encryptor) {
        try {
            return (short) daveEncryptorGetProtocolVersion.invoke(encryptor);
        } catch (Throwable e) {
            throw new LibDaveBindingException(e);
        }
    }

    public static long getMaxCiphertextByteSize(@NonNull MemorySegment encryptor, int mediaType, long frameSize) {
        try {
            return NativeUtils.sizeToLong(
                    daveEncryptorGetMaxCiphertextByteSize.invoke(encryptor, mediaType, toSizeT(frameSize)));
        } catch (Throwable e) {
            throw new LibDaveBindingException(e);
        }
    }

    public static int encrypt(
            @NonNull MemorySegment encryptor,
            int mediaType,
            int ssrc,
            @NonNull MemorySegment frame,
            @NonNull MemorySegment encryptedFrame,
            @NonNull MemorySegment bytesWritten) {
        try {
            return (int) daveEncryptorEncrypt.invoke(
                    encryptor,
                    mediaType,
                    ssrc,
                    frame,
                    toSizeT(frame.byteSize()),
                    encryptedFrame,
                    toSizeT(encryptedFrame.byteSize()),
                    bytesWritten);
        } catch (Throwable e) {
            throw new LibDaveBindingException(e);
        }
    }

    public static void assignSsrcToCodec(@NonNull MemorySegment encryptor, int ssrc, int codecType) {
        try {
            daveEncryptorAssignSsrcToCodec.invoke(encryptor, ssrc, codecType);
        } catch (Throwable e) {
            throw new LibDaveBindingException(e);
        }
    }
}

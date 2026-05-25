#include <jni.h>

#include "engine.h"

extern "C"
JNIEXPORT jstring JNICALL
Java_com_example_chessapp_ChessEngine_sendCommand(
        JNIEnv* env,
        jobject,
        jstring command
)
{
    const char* cmd =
        env->GetStringUTFChars(command, nullptr);

    const char* result =
        process_command(cmd);

    env->ReleaseStringUTFChars(command, cmd);

    return env->NewStringUTF(result);
}
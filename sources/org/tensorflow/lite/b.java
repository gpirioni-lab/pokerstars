package org.tensorflow.lite;

import java.io.File;
import java.nio.ByteBuffer;
import org.tensorflow.lite.InterpreterApi;

public final /* synthetic */ class b {
    public static InterpreterApi a(File file, InterpreterApi.Options options) {
        InterpreterApi.Options.TfLiteRuntime tfLiteRuntime;
        if (options == null) {
            tfLiteRuntime = null;
        } else {
            tfLiteRuntime = options.getRuntime();
        }
        return TensorFlowLite.getFactory(tfLiteRuntime).create(file, options);
    }

    public static InterpreterApi b(ByteBuffer byteBuffer, InterpreterApi.Options options) {
        InterpreterApi.Options.TfLiteRuntime tfLiteRuntime;
        if (options == null) {
            tfLiteRuntime = null;
        } else {
            tfLiteRuntime = options.getRuntime();
        }
        return TensorFlowLite.getFactory(tfLiteRuntime).create(byteBuffer, options);
    }
}

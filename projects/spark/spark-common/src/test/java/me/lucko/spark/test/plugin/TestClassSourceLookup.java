

package me.lucko.spark.test.plugin;

import me.lucko.spark.common.sampler.source.ClassSourceLookup;
import me.lucko.spark.test.TestClass;
import me.lucko.spark.test.TestClass2;
import org.jspecify.annotations.Nullable;

public enum TestClassSourceLookup implements ClassSourceLookup {
    INSTANCE;

    @Override
    public String identify(Class<?> clazz) {
        if (clazz == TestClass.class) {
            return "test";
        } else if (clazz == TestClass2.class) {
            return "test2";
        }
        return null;
    }

    @Override
    public boolean supportsIdentifyingMethodCalls() {
        return true;
    }

    @Override
    public @Nullable String identify(MethodCall methodCall) {
        MethodCall a = new MethodCall("me.lucko.spark.test.TestClass2", "testA", "()V");
        MethodCall b = new MethodCall("me.lucko.spark.test.TestClass2", "testB", "()V");

        if (methodCall.equals(a)) {
            return "test2_A";
        } else if (methodCall.equals(b)) {
            return "test2_B";
        }

        return null;
    }

    @Override
    public @Nullable String identify(MethodCallByLine methodCall) {
        MethodCallByLine a = new MethodCallByLine("me.lucko.spark.test.TestClass2", "testA", 45);
        MethodCallByLine b = new MethodCallByLine("me.lucko.spark.test.TestClass2", "testB", 49);

        if (methodCall.equals(a)) {
            return "test2_A";
        } else if (methodCall.equals(b)) {
            return "test2_B";
        }

        return null;
    }
}



package me.lucko.spark.paper.api;

public interface PaperClassLookup {

    Class<?> lookup(String className) throws Exception;

}

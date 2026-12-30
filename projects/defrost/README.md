# defrost

> A modern take on a minimalist program launcher.

This is a library aimed to replace Mojang's [LegacyLauncher](https://github.com/Mojang/LegacyLauncher), more known as launchwrapper.

The goal is to provide full API compatibility with the original project while providing a more efficient implementation.

We also aim to provide partial compatibility to mods that rely on implementation details, such as reflecting into internal fields, but such workarounds will be handled on a case-by-case basis.

## Developer writeup
*basically a brain dump*

Most usecases of launchwrapper revolve around:
- Classpath manipulation
  - Either via `Launch.classLoader.addURL`, or via reflection
- Use of LaunchClassLoader as a URLClassLoader
  - Sometimes even reflecting into its UCP field (thanks skytils)

I want a classloader builder (modlauncher style) that's able to handle those sorts of dumbfuckery.

Something that can resist every case of:
```java
class Test {
    void test() {
        URLClassLoader ucl = ((URLClassLoader) Launch.classLoader.getParent());
        URLClassLoader ucl2 = ((URLClassLoader) Launch.classLoader.getClass().getClassLoader());
        if (getClass().getClassLoader() instanceof URLClassLoader){
            // should be true
        }
    }
}
```

So *basically*, we need a (parent) (URL)ClassLoader, that loads the (launchwrapper) (URL)ClassLoader, that loads everything.

fuck.

## License

This project is licensed under the [LGPLv3-only license](./LICENSE).
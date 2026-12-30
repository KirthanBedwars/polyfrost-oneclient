

package org.polyfrost.polysprint.client

interface StickyKeyBindingSetter {
    // Mixin_StickyKeyBindingSetter implements it; the class tweaker's injected interface needs a body to compile against
    fun `polySprint$toggle`(value: Boolean): Unit = throw UnsupportedOperationException()
}

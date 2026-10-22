package org.yarokovisty.shift_pizza.util.validation.validate

import org.yarokovisty.shift_pizza.util.validation.validated.Validated

fun interface Validate<out R, V> : (V) -> Validated<R, V> {

    override fun invoke(value: V): Validated<R, V>
}

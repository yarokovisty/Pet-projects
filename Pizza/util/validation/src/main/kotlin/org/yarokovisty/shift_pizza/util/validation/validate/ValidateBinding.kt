package org.yarokovisty.shift_pizza.util.validation.validate

import org.yarokovisty.shift_pizza.util.validation.validated.Invalid
import org.yarokovisty.shift_pizza.util.validation.validated.Valid

operator fun <R, V> Validate<R, V>.plus(
    other: Validate<R, V>
): Validate<R, V> =
    this bind other

private infix fun <R, V> Validate<R, V>.bind(
    other: Validate<R, V>
): Validate<R, V> =
    Validate { value ->
        when (val validated = this(value)) {
            is Invalid -> validated
            is Valid -> other(value)
        }
    }
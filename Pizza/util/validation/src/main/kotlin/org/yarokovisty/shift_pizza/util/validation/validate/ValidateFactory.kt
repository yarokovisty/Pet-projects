package org.yarokovisty.shift_pizza.util.validation.validate

import org.yarokovisty.shift_pizza.util.validation.validated.Invalid
import org.yarokovisty.shift_pizza.util.validation.validated.Valid

inline fun<R, V> validate(
    failure: R,
    crossinline predicate: (value: V) -> Boolean
): Validate<R, V> =
    Validate {
        if (predicate(it)) {
            Valid(it)
        } else {
            Invalid(failure)
        }
    }
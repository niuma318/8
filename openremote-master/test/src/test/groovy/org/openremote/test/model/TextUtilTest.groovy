package org.openremote.test.model

import org.openremote.model.util.TextUtil
import spock.lang.Specification

class TextUtilTest extends Specification {

    def "toLowerCamelCase should convert underscore separated text without duplicating the source string"() {
        expect:
        TextUtil.toLowerCamelCase("HELLO_WORLD") == "helloWorld"
        TextUtil.toLowerCamelCase("already_lower") == "alreadyLower"
        TextUtil.toLowerCamelCase("mixed_CASE_value") == "mixedCaseValue"
    }

    def "toLowerCamelCase should handle null empty and repeated underscores"() {
        expect:
        TextUtil.toLowerCamelCase(null) == null
        TextUtil.toLowerCamelCase("") == ""
        TextUtil.toLowerCamelCase("__HELLO__WORLD__") == "helloWorld"
    }

    def "toProperCase should be null safe and preserve empty values"() {
        expect:
        TextUtil.toProperCase(null) == null
        TextUtil.toProperCase("") == ""
        TextUtil.toProperCase("hELLo") == "Hello"
    }
}

package com.gitlab.sszuev.i3556

import org.apache.jena.ontapi.OntModelFactory
import org.apache.jena.ontapi.model.OntProperty

fun main() {
    val dp = OntModelFactory.createModel().createDataProperty("x")
    val m1 = dp.model
    m1.write(System.out, "ttl")

    val p = m1.ontObjects(OntProperty::class.java).findFirst().get()
    val m2 = p.model
    m2.write(System.out, "ttl")
}
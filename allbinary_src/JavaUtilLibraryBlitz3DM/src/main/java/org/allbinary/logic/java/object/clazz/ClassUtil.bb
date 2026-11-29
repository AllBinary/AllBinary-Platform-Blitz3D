; jpackage org.allbinary.logic.java.anyType.clazz
; jclass ClassUtil extends Object
Global ClassUtil__sinit% = 0
Function ClassUtil__clinit%()
    If (ClassUtil__sinit <> 0) Then
        Return 0
    EndIf
    ClassUtil__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ClassUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function ClassUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ClassUtil__initFields(this)
    Return 0
    Return 0
End Function
Function ClassUtil__new_0%()
    Local this%
    ClassUtil__clinit()
    this = jnew(jcid_ClassUtil, jsize_ClassUtil)
    ClassUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ClassUtil__s_viewAll_2__pOS%(p_anyType%, p_lineBreak%)
    Local l_anyType%, l_lineBreak%
    ClassUtil__clinit()
    l_anyType = p_anyType
    l_lineBreak = p_lineBreak
    If (l_anyType <> 0) Then
        Return ClassUtil__s_viewAll_2__hUS(jr_classNameOf(l_anyType), l_lineBreak)
    Else
        Return jr_str(jls_ead85100569b5a9f)
    EndIf
    Return 0
    Return 0
End Function
Function ClassUtil__s_viewAll_2__pOS%(p_myClass%, p_lineBreak%)
    Local l_myClass%, l_lineBreak%, l_stringBuffer%, l_classes%, l_index%, jfirst_N67262%
    ClassUtil__clinit()
    l_myClass = p_myClass
    l_lineBreak = p_lineBreak
    If (l_myClass <> 0) Then
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_classes = jm_getClasses_0(l_myClass)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, l_lineBreak)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_4530a9f45625f6a8))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_getName_0(l_myClass))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_72642c7d97bd16a3))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_appendint_1__hI(l_stringBuffer, jr_alen(l_classes))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_1f795c6dfee0a620))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, l_lineBreak)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, l_lineBreak)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_42ccc232d9b0da10))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, l_lineBreak)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_index = 0
        jfirst_N67262 = 1
        Repeat
            If (Not jfirst_N67262) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N67262 = 0
            If (Not (l_index < jr_alen(l_classes))) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_4530a9f45625f6a8))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jm_getName_0(jr_aget(l_classes, l_index)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, l_lineBreak)
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hU(l_stringBuffer, InterfaceUtil__s_viewAll_2__hOS(l_myClass, l_lineBreak))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, l_lineBreak)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hU(l_stringBuffer, ConstructorUtil__s_viewAll_2__hOS(l_myClass, l_lineBreak))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, l_lineBreak)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hU(l_stringBuffer, MethodUtil__s_viewAll_2__hOS(l_myClass, l_lineBreak))
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return jm_toString_0(l_stringBuffer)
    Else
        Return jr_str(jls_5ffeb9b52f3891aa)
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_1f795c6dfee0a620 " other classes"
; jstr jls_42ccc232d9b0da10 "Classes: "
; jstr jls_4530a9f45625f6a8 "Class: "
; jstr jls_5ffeb9b52f3891aa "Class Null"
; jstr jls_72642c7d97bd16a3 " uses "
; jstr jls_ead85100569b5a9f "Object Null"


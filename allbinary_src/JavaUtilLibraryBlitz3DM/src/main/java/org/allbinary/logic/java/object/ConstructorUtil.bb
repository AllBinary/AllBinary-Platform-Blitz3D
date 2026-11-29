; jpackage org.allbinary.logic.java.anyType
; jclass ConstructorUtil extends Object
Global ConstructorUtil__sinit% = 0
Function ConstructorUtil__clinit%()
    If (ConstructorUtil__sinit <> 0) Then
        Return 0
    EndIf
    ConstructorUtil__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ConstructorUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function ConstructorUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ConstructorUtil__initFields(this)
    Return 0
    Return 0
End Function
Function ConstructorUtil__new_0%()
    Local this%
    ConstructorUtil__clinit()
    this = jnew(jcid_ConstructorUtil, jsize_ConstructorUtil)
    ConstructorUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ConstructorUtil__s_viewAll_2__pOS%(p_myClass%, p_lineBreak%)
    Local l_myClass%, l_lineBreak%, l_stringBuffer%, l_constructor%, l_index%, jfirst_N66843%
    ConstructorUtil__clinit()
    l_myClass = p_myClass
    l_lineBreak = p_lineBreak
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_constructor = jm_getConstructors_0(l_myClass)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_0b3c8d8ecae531b3))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_lineBreak)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N66843 = 1
    Repeat
        If (Not jfirst_N66843) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N66843 = 0
        If (Not (l_index < jr_alen(l_constructor))) Then
            Exit
        EndIf
        jm_append_1__hU(l_stringBuffer, ConstructorUtil__s_view_2__hOS(jr_aget(l_constructor, l_index), l_lineBreak))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function ConstructorUtil__s_view_2__pOS%(p_constructor%, p_lineBreak%)
    Local l_constructor%, l_lineBreak%, l_commonSeps%, l_stringBuffer%, l_classes%, l_index%
    Local jfirst_N67322%
    ConstructorUtil__clinit()
    l_constructor = p_constructor
    l_lineBreak = p_lineBreak
    If (l_constructor <> 0) Then
        l_commonSeps = CommonSeps__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_getName_0(l_constructor))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_classes = jm_getParameterTypes_0(l_constructor)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_index = 0
        jfirst_N67322 = 1
        Repeat
            If (Not jfirst_N67322) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N67322 = 0
            If (Not (l_index < jr_alen(l_classes))) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_SPACE(l_commonSeps))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jm_getName_0(jr_aget(l_classes, l_index)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_COLON(l_commonSeps))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_appendint_1__hI(l_stringBuffer, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, l_lineBreak)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return jm_toString_0(l_stringBuffer)
    Else
        Return jr_str(jls_b721a47d8646a48e)
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_0b3c8d8ecae531b3 "Constructors: "
; jstr jls_b721a47d8646a48e "Constructor Null"


; jpackage org.allbinary.logic.java.anyType
; jclass InterfaceUtil extends Object
Global InterfaceUtil__sinit% = 0
Function InterfaceUtil__clinit%()
    If (InterfaceUtil__sinit <> 0) Then
        Return 0
    EndIf
    InterfaceUtil__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function InterfaceUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function InterfaceUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InterfaceUtil__initFields(this)
    Return 0
    Return 0
End Function
Function InterfaceUtil__new_0%()
    Local this%
    InterfaceUtil__clinit()
    this = jnew(jcid_InterfaceUtil, jsize_InterfaceUtil)
    InterfaceUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InterfaceUtil__s_viewAll_2__pOS%(p_myClass%, p_lineBreak%)
    Local l_myClass%, l_lineBreak%, l_stringBuffer%, l_interfaces%, l_index%, jfirst_N66867%
    InterfaceUtil__clinit()
    l_myClass = p_myClass
    l_lineBreak = p_lineBreak
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_interfaces = jm_getInterfaces_0(l_myClass)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_lineBreak)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_f7b5afbdea37ce75))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_lineBreak)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N66867 = 1
    Repeat
        If (Not jfirst_N66867) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N66867 = 0
        If (Not (l_index < jr_alen(l_interfaces))) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_2e966cbe5fae527e))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_getName_0(jr_aget(l_interfaces, l_index)))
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
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function InterfaceUtil__s_getClass_2__pSA%(p_interfaceName%, p_interfaces%)
    Local l_interfaceName%, l_interfaces%, jt_0%, l_index%, jfirst_N67238%
    InterfaceUtil__clinit()
    l_interfaceName = p_interfaceName
    l_interfaces = p_interfaces
    jt_0 = ((l_interfaceName <> 0) And (l_interfaces <> 0))
    If jt_0 Then
        jt_0 = (jr_alen(l_interfaces) > 0)
    EndIf
    If jt_0 Then
        l_index = 0
        jfirst_N67238 = 1
        Repeat
            If (Not jfirst_N67238) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N67238 = 0
            If (Not (l_index < jr_alen(l_interfaces))) Then
                Exit
            EndIf
            If (jm_indexOf_1__hS(jm_getName_0(jr_aget(l_interfaces, l_index)), l_interfaceName) >= 0) Then
                Return jr_aget(l_interfaces, l_index)
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function InterfaceUtil__s_isImplemented_2__pOO%(p_clazz%, p_anyType%)
    Local l_clazz%, l_anyType%, l_classes%, l_index%, jfirst_N67567%
    InterfaceUtil__clinit()
    l_clazz = p_clazz
    l_anyType = p_anyType
    l_classes = jm_getInterfaces_0(jr_classNameOf(l_anyType))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N67567 = 1
    Repeat
        If (Not jfirst_N67567) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N67567 = 0
        If (Not (l_index < jr_alen(l_classes))) Then
            Exit
        EndIf
        If (jm_compareTo_1__hS(jm_getName_0(l_clazz), jm_getName_0(jr_aget(l_classes, l_index))) = 0) Then
            Return 1
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function InterfaceUtil__s_isImplemented_2__pSO%(p_className%, p_anyType%)
    Local l_className%, l_anyType%, l_classes%, l_index%, jfirst_N67856%
    InterfaceUtil__clinit()
    l_className = p_className
    l_anyType = p_anyType
    l_classes = jm_getInterfaces_0(jr_classNameOf(l_anyType))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N67856 = 1
    Repeat
        If (Not jfirst_N67856) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N67856 = 0
        If (Not (l_index < jr_alen(l_classes))) Then
            Exit
        EndIf
        If (jm_indexOf_1__hS(jm_getName_0(jr_aget(l_classes, l_index)), l_className) = 0) Then
            Return 1
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function InterfaceUtil__s_isImplementedView_2__pOO%(p_clazz%, p_anyType%)
    Local l_clazz%, l_anyType%, l_stringBuffer%, l_classes%, l_index%, jfirst_N68210%
    InterfaceUtil__clinit()
    l_clazz = p_clazz
    l_anyType = p_anyType
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_classes = jm_getInterfaces_0(jr_classNameOf(l_anyType))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_b08a9f0e4ca4d2cf))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N68210 = 1
    Repeat
        If (Not jfirst_N68210) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N68210 = 0
        If (Not (l_index < jr_alen(l_classes))) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_getName_0(l_clazz))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_f765ac0faceb3941))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_getName_0(jr_aget(l_classes, l_index)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_getName_0(jr_aget(l_classes, l_index)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_NEW_LINE(CommonSeps__s_getInstance_0()))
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
; jstr jls_2e966cbe5fae527e "Interface: "
; jstr jls_b08a9f0e4ca4d2cf "isImplementedView: ~000A"
; jstr jls_f765ac0faceb3941 " should be = "
; jstr jls_f7b5afbdea37ce75 "Interfaces: "


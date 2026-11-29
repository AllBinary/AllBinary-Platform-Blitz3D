; jpackage org.allbinary.logic.visual.transform.generator
; jclass TransformsGeneratorUtil extends Object
; jfield TransformsGeneratorUtil logUtil
Global TransformsGeneratorUtil__sinit% = 0
Global TransformsGeneratorUtil__sv_instance% = 0
Function TransformsGeneratorUtil__sget_instance%()
    TransformsGeneratorUtil__clinit()
    Return TransformsGeneratorUtil__sv_instance
    Return 0
End Function
Function TransformsGeneratorUtil__sset_instance%(v%)
    TransformsGeneratorUtil__clinit()
    TransformsGeneratorUtil__sv_instance = v
    Return v
    Return 0
End Function
Function TransformsGeneratorUtil__clinit%()
    If (TransformsGeneratorUtil__sinit <> 0) Then
        Return 0
    EndIf
    TransformsGeneratorUtil__sinit = 1
    Object__clinit()
    TransformsGeneratorUtil__sv_instance = TransformsGeneratorUtil__new_0()
    Return 0
    Return 0
End Function
Function TransformsGeneratorUtil__initFields%(this%)
    TransformsGeneratorUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransformsGeneratorUtil__s_getInstance_0%()
    TransformsGeneratorUtil__clinit()
    Return TransformsGeneratorUtil__sget_instance()
    Return 0
    Return 0
End Function
Function TransformsGeneratorUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransformsGeneratorUtil__initFields(this)
    Return 0
    Return 0
End Function
Function TransformsGeneratorUtil__new_0%()
    Local this%
    TransformsGeneratorUtil__clinit()
    this = jnew(jcid_TransformsGeneratorUtil, jsize_TransformsGeneratorUtil)
    TransformsGeneratorUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransformsGeneratorUtil__m_generateComponentsFromObjectConfig_3__pOOS%(this%, p_abeClientInformation%, p_transformInfoInterface%, p_group%)
    Local l_abeClientInformation%, l_transformInfoInterface%, l_group%, l_transformInfoObjectConfigInterface%
    Local l_result%
    l_abeClientInformation = p_abeClientInformation
    l_transformInfoInterface = p_transformInfoInterface
    l_group = p_group
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(TransformsGeneratorUtil__uget_logUtil(this), jr_concat(jr_str(jls_68a99be1589a8a6d), l_group), this, jr_str(jls_04d8e732f3765f5e))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_transformInfoObjectConfigInterface = jm_getObjectConfigInterface_0(l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_result = jm_generateComponentsFromObjectConfig_4__hOOOS(this, l_abeClientInformation, l_transformInfoObjectConfigInterface, l_transformInfoInterface, l_group)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(TransformsGeneratorUtil__uget_logUtil(this), jr_concat(jr_str(jls_8b3781cb99c095f3), l_group), this, jr_str(jls_04d8e732f3765f5e))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_result
    Return 0
    Return 0
End Function
Function TransformsGeneratorUtil__m_generateComponentsFromObjectConfig_4__pOOOS%(this%, p_abeClientInformation%, p_transformInfoObjectConfigInterface%, p_transformInfoInterface%, p_group%)
    Local l_abeClientInformation%, l_transformInfoObjectConfigInterface%, l_transformInfoInterface%
    Local l_group%, l_transformInfoObjectConfigComponentVector%, l_stringBuffer%, l_size%, l_index%
    Local jfirst_N70642%, l_transformInfoObjectConfigComponent%
    l_abeClientInformation = p_abeClientInformation
    l_transformInfoObjectConfigInterface = p_transformInfoObjectConfigInterface
    l_transformInfoInterface = p_transformInfoInterface
    l_group = p_group
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(TransformsGeneratorUtil__uget_logUtil(this), jr_concat(jr_str(jls_68a99be1589a8a6d), l_group), this, jr_str(jls_1724ba618f37e857))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_transformInfoObjectConfigComponentVector = jm_getTransformsGroup_1__hS(l_transformInfoObjectConfigInterface, l_group)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_112e626b00eb4335))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_appendint_1__hI(l_stringBuffer, jm_size_0(l_transformInfoObjectConfigComponentVector))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_5d2ff288d82d75d4))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, l_group)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(TransformsGeneratorUtil__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_1724ba618f37e857))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_size_0(l_transformInfoObjectConfigComponentVector) < 1) Then
        jthrow(Exception__new_1(jr_str(jls_ce350970e5db44c9)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_size = jm_size_0(l_transformInfoObjectConfigComponentVector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N70642 = 1
    Repeat
        If (Not jfirst_N70642) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N70642 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_transformInfoObjectConfigComponent = jm_get_1__hI(l_transformInfoObjectConfigComponentVector, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_generate_3__hOOO(TransformGeneratorUtil__s_getInstance_0(), l_abeClientInformation, l_transformInfoObjectConfigComponent, l_transformInfoInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(TransformsGeneratorUtil__uget_logUtil(this), jr_concat(jr_str(jls_d4d3f59457c51264), l_group), this, jr_str(jls_1724ba618f37e857))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_0f41da85b7921745))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(l_transformInfoInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_9a73e5b6a42e4b29))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_04d8e732f3765f5e "generateComponentsFromObjectConfig(2)"
; jstr jls_0f41da85b7921745 "<!-- Generated all template views successfully for View: "
; jstr jls_112e626b00eb4335 "Processing "
; jstr jls_1724ba618f37e857 "generateComponentsFromObjectConfig()"
; jstr jls_5d2ff288d82d75d4 " Components Group: "
; jstr jls_68a99be1589a8a6d "Started Group: "
; jstr jls_8b3781cb99c095f3 "End Group: "
; jstr jls_9a73e5b6a42e4b29 "-->"
; jstr jls_ce350970e5db44c9 "No Pages Generated For Template."
; jstr jls_d4d3f59457c51264 "Done Group: "


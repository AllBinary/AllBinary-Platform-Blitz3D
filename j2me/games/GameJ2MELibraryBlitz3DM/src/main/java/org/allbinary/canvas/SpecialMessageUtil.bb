; jpackage org.allbinary.canvas
; jclass SpecialMessageUtil extends Object
Global SpecialMessageUtil__sinit% = 0
Global SpecialMessageUtil__sv_SINGLETON% = 0
Function SpecialMessageUtil__sget_SINGLETON%()
    SpecialMessageUtil__clinit()
    Return SpecialMessageUtil__sv_SINGLETON
    Return 0
End Function
Function SpecialMessageUtil__sset_SINGLETON%(v%)
    SpecialMessageUtil__clinit()
    SpecialMessageUtil__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function SpecialMessageUtil__clinit%()
    If (SpecialMessageUtil__sinit <> 0) Then
        Return 0
    EndIf
    SpecialMessageUtil__sinit = 1
    Object__clinit()
    SpecialMessageUtil__sv_SINGLETON = SpecialMessageUtil__new_0()
    Return 0
    Return 0
End Function
Function SpecialMessageUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function SpecialMessageUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return SpecialMessageUtil__initFields(this)
    Return 0
End Function
Function SpecialMessageUtil__new_0%()
    Local this%
    SpecialMessageUtil__clinit()
    this = jnew(jcid_SpecialMessageUtil, jsize_SpecialMessageUtil)
    SpecialMessageUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SpecialMessageUtil__s_getInstance_0%()
    SpecialMessageUtil__clinit()
    Return SpecialMessageUtil__sget_SINGLETON()
    Return 0
    Return 0
End Function
Function SpecialMessageUtil__m_get_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, Memory__s_getInfo_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SPACE(CommonSeps__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(GameStatisticsFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SPACE(CommonSeps__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_25bbb065e4d8d8d8))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isDefault_1__hU(Features__s_getInstance_0(), jgetf_OPENGL_AUTO_SELECT(OpenGLFeatureFactory__s_getInstance_0())) <> 0) Then
        jm_append_1__hS(l_stringBuffer, jm_getName_0(jgetf_OPENGL_AUTO_SELECT(OpenGLFeatureFactory__s_getInstance_0())))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_append_1__hS(l_stringBuffer, jm_getName_0(jgetf_OPENGL_MINIMUM(OpenGLFeatureFactory__s_getInstance_0())))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_25bbb065e4d8d8d8 " Option: "


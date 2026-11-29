; jpackage org.allbinary.game.input.form
; jclass NullRTSFormInputFactory extends Object
Global NullRTSFormInputFactory__sinit% = 0
Global NullRTSFormInputFactory__sv_SINGLETON% = 0
Function NullRTSFormInputFactory__sget_SINGLETON%()
    NullRTSFormInputFactory__clinit()
    Return NullRTSFormInputFactory__sv_SINGLETON
    Return 0
End Function
Function NullRTSFormInputFactory__sset_SINGLETON%(v%)
    NullRTSFormInputFactory__clinit()
    NullRTSFormInputFactory__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function NullRTSFormInputFactory__clinit%()
    If (NullRTSFormInputFactory__sinit <> 0) Then
        Return 0
    EndIf
    NullRTSFormInputFactory__sinit = 1
    Object__clinit()
    NullRTSFormInputFactory__sv_SINGLETON = RTSFormInput__new_1(jgetf_NONE_ARRAY(BasicGroupFactory__s_getInstance_0()))
    Return 0
    Return 0
End Function
Function NullRTSFormInputFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function NullRTSFormInputFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NullRTSFormInputFactory__initFields(this)
    Return 0
End Function
Function NullRTSFormInputFactory__new_0%()
    Local this%
    NullRTSFormInputFactory__clinit()
    this = jnew(jcid_NullRTSFormInputFactory, jsize_NullRTSFormInputFactory)
    NullRTSFormInputFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NullRTSFormInputFactory__s_getInstance_0%()
    NullRTSFormInputFactory__clinit()
    Return NullRTSFormInputFactory__sget_SINGLETON()
    Return 0
    Return 0
End Function


; jpackage org.allbinary.game.ag.layer.hud.basic
; jclass NumberStringHudFactory extends Object
; jfield NumberStringHudFactory NULL_NUMBER_STRING_HUD
Global NumberStringHudFactory__sinit% = 0
Global NumberStringHudFactory__sv_instance% = 0
Function NumberStringHudFactory__sget_instance%()
    NumberStringHudFactory__clinit()
    Return NumberStringHudFactory__sv_instance
    Return 0
End Function
Function NumberStringHudFactory__sset_instance%(v%)
    NumberStringHudFactory__clinit()
    NumberStringHudFactory__sv_instance = v
    Return v
    Return 0
End Function
Function NumberStringHudFactory__clinit%()
    If (NumberStringHudFactory__sinit <> 0) Then
        Return 0
    EndIf
    NumberStringHudFactory__sinit = 1
    Object__clinit()
    NumberStringHudFactory__sv_instance = NullUtil__s_getInstance_0()
    Return 0
    Return 0
End Function
Function NumberStringHudFactory__initFields%(this%)
    NumberStringHudFactory__uset_NULL_NUMBER_STRING_HUD(this, jm_createHud_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NumberStringHudFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NumberStringHudFactory__initFields(this)
    Return 0
End Function
Function NumberStringHudFactory__new_0%()
    Local this%
    NumberStringHudFactory__clinit()
    this = jnew(jcid_NumberStringHudFactory, jsize_NumberStringHudFactory)
    NumberStringHudFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NumberStringHudFactory__s_getInstance_0%()
    NumberStringHudFactory__clinit()
    If (NumberStringHudFactory__sget_instance() = NullUtil__s_getInstance_0()) Then
        NumberStringHudFactory__sset_instance(NumberStringHudFactory__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return NumberStringHudFactory__sget_instance()
    Return 0
    Return 0
End Function
Function NumberStringHudFactory__m_createHud_0%(this%)
    Local jt_0%, l_e%, l_logUtil%, l_commonStrings%
    Repeat
        Return NumberStringHud__new_6(jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), 9, jgetf_ABSOLUTE(BasicHudFactory__s_getInstance_0()), 1, 0, jgetf_NULL_COLOR(BasicColorFactory__s_getInstance_0()))
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_logUtil = LogUtil__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_4__hSOSU(l_logUtil, jgetf_EXCEPTION(l_commonStrings), this, jgetf_CONSTRUCTOR(l_commonStrings), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jthrow(RuntimeException__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function


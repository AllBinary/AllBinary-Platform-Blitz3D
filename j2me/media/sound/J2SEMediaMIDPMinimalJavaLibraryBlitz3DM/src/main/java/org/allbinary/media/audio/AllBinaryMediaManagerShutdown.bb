; jpackage org.allbinary.media.audio
; jclass AllBinaryMediaManagerShutdown extends Object
Global AllBinaryMediaManagerShutdown__sinit% = 0
Global AllBinaryMediaManagerShutdown__sv_instance% = 0
Function AllBinaryMediaManagerShutdown__sget_instance%()
    AllBinaryMediaManagerShutdown__clinit()
    Return AllBinaryMediaManagerShutdown__sv_instance
    Return 0
End Function
Function AllBinaryMediaManagerShutdown__sset_instance%(v%)
    AllBinaryMediaManagerShutdown__clinit()
    AllBinaryMediaManagerShutdown__sv_instance = v
    Return v
    Return 0
End Function
Function AllBinaryMediaManagerShutdown__clinit%()
    If (AllBinaryMediaManagerShutdown__sinit <> 0) Then
        Return 0
    EndIf
    AllBinaryMediaManagerShutdown__sinit = 1
    Object__clinit()
    AllBinaryMediaManagerShutdown__sv_instance = AllBinaryMediaManagerShutdown__new_0()
    Return 0
    Return 0
End Function
Function AllBinaryMediaManagerShutdown__initFields%(this%)
    Return 0
    Return 0
End Function
Function AllBinaryMediaManagerShutdown__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return AllBinaryMediaManagerShutdown__initFields(this)
    Return 0
End Function
Function AllBinaryMediaManagerShutdown__new_0%()
    Local this%
    AllBinaryMediaManagerShutdown__clinit()
    this = jnew(jcid_AllBinaryMediaManagerShutdown, jsize_AllBinaryMediaManagerShutdown)
    AllBinaryMediaManagerShutdown__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AllBinaryMediaManagerShutdown__s_shutdown_1__pO%(p_soundsFactoryInterface%)
    Local l_soundsFactoryInterface%, l_logUtil%, l_commonStrings%
    AllBinaryMediaManagerShutdown__clinit()
    l_soundsFactoryInterface = p_soundsFactoryInterface
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS__xString_AllBinaryMediaManagerShutdown_String(l_logUtil, jgetf_START(l_commonStrings), AllBinaryMediaManagerShutdown__uget_instance(0), jr_str(jls_5924f03a95ee6f72))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryMediaManager__s_shutdown_1__hO__xSoundsFactoryInterface(l_soundsFactoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_5924f03a95ee6f72 "shutdown"


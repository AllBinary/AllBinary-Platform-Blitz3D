; jpackage org.allbinary.media.audio
; jclass UpgradeSound extends CompositeSound
Global UpgradeSound__sinit% = 0
Global UpgradeSound__sv_soundInterface% = 0
Function UpgradeSound__sget_soundInterface%()
    UpgradeSound__clinit()
    Return UpgradeSound__sv_soundInterface
    Return 0
End Function
Function UpgradeSound__sset_soundInterface%(v%)
    UpgradeSound__clinit()
    UpgradeSound__sv_soundInterface = v
    Return v
    Return 0
End Function
Function UpgradeSound__clinit%()
    If (UpgradeSound__sinit <> 0) Then
        Return 0
    EndIf
    UpgradeSound__sinit = 1
    CompositeSound__clinit()
    UpgradeSound__sv_soundInterface = UpgradeSound__new_0()
    Return 0
    Return 0
End Function
Function UpgradeSound__initFields%(this%)
    Return 0
    Return 0
End Function
Function UpgradeSound__init_0%(this%)
    CompositeSound__init_1(this, jr_str(jls_ea22568eeb1e4dc2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpgradeSound__initFields(this)
    Return 0
    Return 0
End Function
Function UpgradeSound__new_0%()
    Local this%
    UpgradeSound__clinit()
    this = jnew(jcid_UpgradeSound, jsize_UpgradeSound)
    UpgradeSound__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UpgradeSound__s_getInstance_0%()
    UpgradeSound__clinit()
    Return UpgradeSound__sget_soundInterface()
    Return 0
    Return 0
End Function
; jstr jls_ea22568eeb1e4dc2 "resource:/wav/upgrade.wav"


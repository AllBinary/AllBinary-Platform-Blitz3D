; jpackage org.allbinary.media.audio
; jclass DowngradeSound extends CompositeSound
Global DowngradeSound__sinit% = 0
Global DowngradeSound__sv_soundInterface% = 0
Function DowngradeSound__sget_soundInterface%()
    DowngradeSound__clinit()
    Return DowngradeSound__sv_soundInterface
    Return 0
End Function
Function DowngradeSound__sset_soundInterface%(v%)
    DowngradeSound__clinit()
    DowngradeSound__sv_soundInterface = v
    Return v
    Return 0
End Function
Function DowngradeSound__clinit%()
    If (DowngradeSound__sinit <> 0) Then
        Return 0
    EndIf
    DowngradeSound__sinit = 1
    CompositeSound__clinit()
    DowngradeSound__sv_soundInterface = DowngradeSound__new_0()
    Return 0
    Return 0
End Function
Function DowngradeSound__initFields%(this%)
    Return 0
    Return 0
End Function
Function DowngradeSound__init_0%(this%)
    CompositeSound__init_1(this, jr_str(jls_5c7c7b82aacbabc6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DowngradeSound__initFields(this)
    Return 0
    Return 0
End Function
Function DowngradeSound__new_0%()
    Local this%
    DowngradeSound__clinit()
    this = jnew(jcid_DowngradeSound, jsize_DowngradeSound)
    DowngradeSound__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DowngradeSound__s_getInstance_0%()
    DowngradeSound__clinit()
    Return DowngradeSound__sget_soundInterface()
    Return 0
    Return 0
End Function
; jstr jls_5c7c7b82aacbabc6 "resource:/wav/downgrade.wav"


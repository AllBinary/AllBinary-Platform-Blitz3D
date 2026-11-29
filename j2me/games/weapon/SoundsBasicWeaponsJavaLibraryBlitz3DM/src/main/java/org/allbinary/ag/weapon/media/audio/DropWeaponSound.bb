; jpackage org.allbinary.ag.weapon.media.audio
; jclass DropWeaponSound extends CompositeSound
Global DropWeaponSound__sinit% = 0
Global DropWeaponSound__sv_soundInterface% = 0
Function DropWeaponSound__sget_soundInterface%()
    DropWeaponSound__clinit()
    Return DropWeaponSound__sv_soundInterface
    Return 0
End Function
Function DropWeaponSound__sset_soundInterface%(v%)
    DropWeaponSound__clinit()
    DropWeaponSound__sv_soundInterface = v
    Return v
    Return 0
End Function
Function DropWeaponSound__clinit%()
    If (DropWeaponSound__sinit <> 0) Then
        Return 0
    EndIf
    DropWeaponSound__sinit = 1
    CompositeSound__clinit()
    DropWeaponSound__sv_soundInterface = DropWeaponSound__new_0()
    Return 0
    Return 0
End Function
Function DropWeaponSound__initFields%(this%)
    Return 0
    Return 0
End Function
Function DropWeaponSound__init_0%(this%)
    CompositeSound__init_1(this, jr_str(jls_97571a7f80609353))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DropWeaponSound__initFields(this)
    Return 0
    Return 0
End Function
Function DropWeaponSound__new_0%()
    Local this%
    DropWeaponSound__clinit()
    this = jnew(jcid_DropWeaponSound, jsize_DropWeaponSound)
    DropWeaponSound__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DropWeaponSound__s_getInstance_0%()
    DropWeaponSound__clinit()
    Return DropWeaponSound__sget_soundInterface()
    Return 0
    Return 0
End Function
; jstr jls_97571a7f80609353 "resource:/wav/mine.wav"


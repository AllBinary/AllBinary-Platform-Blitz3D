; jpackage org.allbinary.media.audio
; jclass SoundStrings extends Object
; jfield SoundStrings STOP_ALL CLOSE_ALL SOUND INIT_SOUND STOPPING_SOUND CLOSING_SOUND
Global SoundStrings__sinit% = 0
Global SoundStrings__sv_instance% = 0
Function SoundStrings__sget_instance%()
    SoundStrings__clinit()
    Return SoundStrings__sv_instance
    Return 0
End Function
Function SoundStrings__sset_instance%(v%)
    SoundStrings__clinit()
    SoundStrings__sv_instance = v
    Return v
    Return 0
End Function
Function SoundStrings__clinit%()
    If (SoundStrings__sinit <> 0) Then
        Return 0
    EndIf
    SoundStrings__sinit = 1
    Object__clinit()
    SoundStrings__sv_instance = SoundStrings__new_0()
    Return 0
    Return 0
End Function
Function SoundStrings__initFields%(this%)
    SoundStrings__uset_STOP_ALL(this, jr_str(jls_092da92381b0a8ad))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SoundStrings__uset_CLOSE_ALL(this, jr_str(jls_53d900ddc162a69e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SoundStrings__uset_SOUND(this, jr_str(jls_e88ef2136c9b2e35))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SoundStrings__uset_INIT_SOUND(this, jr_str(jls_1a8569988a2a69a0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SoundStrings__uset_STOPPING_SOUND(this, jr_str(jls_26279d9e8185f653))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SoundStrings__uset_CLOSING_SOUND(this, jr_str(jls_1cad6501d8df0059))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SoundStrings__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return SoundStrings__initFields(this)
    Return 0
End Function
Function SoundStrings__new_0%()
    Local this%
    SoundStrings__clinit()
    this = jnew(jcid_SoundStrings, jsize_SoundStrings)
    SoundStrings__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SoundStrings__s_getInstance_0%()
    SoundStrings__clinit()
    Return SoundStrings__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_092da92381b0a8ad "stopAll"
; jstr jls_1a8569988a2a69a0 "Initializing Sound: "
; jstr jls_1cad6501d8df0059 "Closing Sound: "
; jstr jls_26279d9e8185f653 "Stopping Sound: "
; jstr jls_53d900ddc162a69e "closeAll"
; jstr jls_e88ef2136c9b2e35 " Sound: "


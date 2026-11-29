; jpackage org.allbinary.media.audio
; jclass NullAudioFormat extends Object
Global NullAudioFormat__sinit% = 0
Global NullAudioFormat__sv_NULL_AUDIO_FORMAT% = 0
Function NullAudioFormat__sget_NULL_AUDIO_FORMAT%()
    NullAudioFormat__clinit()
    Return NullAudioFormat__sv_NULL_AUDIO_FORMAT
    Return 0
End Function
Function NullAudioFormat__sset_NULL_AUDIO_FORMAT%(v%)
    NullAudioFormat__clinit()
    NullAudioFormat__sv_NULL_AUDIO_FORMAT = v
    Return v
    Return 0
End Function
Function NullAudioFormat__clinit%()
    If (NullAudioFormat__sinit <> 0) Then
        Return 0
    EndIf
    NullAudioFormat__sinit = 1
    Object__clinit()
    NullAudioFormat__sv_NULL_AUDIO_FORMAT = AudioFormat__new_7(jgetf_PCM_UNSIGNED(AudioFormat__sget_Encoding()), 0, 0, 0, 0, 0, 0)
    Return 0
    Return 0
End Function
Function NullAudioFormat__initFields%(this%)
    Return 0
    Return 0
End Function
Function NullAudioFormat__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NullAudioFormat__initFields(this)
    Return 0
End Function
Function NullAudioFormat__new_0%()
    Local this%
    NullAudioFormat__clinit()
    this = jnew(jcid_NullAudioFormat, jsize_NullAudioFormat)
    NullAudioFormat__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function


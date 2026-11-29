; jpackage org.allbinary.audio
; jclass AudioContentTypeDataFactory extends Object
; jfield AudioContentTypeDataFactory MIME_AUDIO_TONE MIME_AUDIO_AMR MIME_AUDIO_AMR_WB MIME_AUDIO_WAV MIME_AUDIO_MIDI MIME_AUDIO_SP_MIDI
Global AudioContentTypeDataFactory__sinit% = 0
Global AudioContentTypeDataFactory__sv_instance% = 0
Function AudioContentTypeDataFactory__sget_instance%()
    AudioContentTypeDataFactory__clinit()
    Return AudioContentTypeDataFactory__sv_instance
    Return 0
End Function
Function AudioContentTypeDataFactory__sset_instance%(v%)
    AudioContentTypeDataFactory__clinit()
    AudioContentTypeDataFactory__sv_instance = v
    Return v
    Return 0
End Function
Function AudioContentTypeDataFactory__clinit%()
    If (AudioContentTypeDataFactory__sinit <> 0) Then
        Return 0
    EndIf
    AudioContentTypeDataFactory__sinit = 1
    Object__clinit()
    AudioContentTypeDataFactory__sv_instance = AudioContentTypeDataFactory__new_0()
    Return 0
    Return 0
End Function
Function AudioContentTypeDataFactory__initFields%(this%)
    AudioContentTypeDataFactory__uset_MIME_AUDIO_TONE(this, AudioContentTypeData__new_1(jr_str(jls_df4ff1f5219e332c)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AudioContentTypeDataFactory__uset_MIME_AUDIO_AMR(this, AudioContentTypeData__new_1(jr_str(jls_35a58ae7fd52cba2)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AudioContentTypeDataFactory__uset_MIME_AUDIO_AMR_WB(this, AudioContentTypeData__new_1(jr_str(jls_3a347388770babe7)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AudioContentTypeDataFactory__uset_MIME_AUDIO_WAV(this, AudioContentTypeData__new_1(jr_str(jls_8bc097fdf25548aa)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AudioContentTypeDataFactory__uset_MIME_AUDIO_MIDI(this, AudioContentTypeData__new_1(jr_str(jls_5828c7ae0ab599d1)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AudioContentTypeDataFactory__uset_MIME_AUDIO_SP_MIDI(this, AudioContentTypeData__new_1(jr_str(jls_2c58b22fda66f225)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AudioContentTypeDataFactory__s_getInstance_0%()
    AudioContentTypeDataFactory__clinit()
    Return AudioContentTypeDataFactory__sget_instance()
    Return 0
    Return 0
End Function
Function AudioContentTypeDataFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AudioContentTypeDataFactory__initFields(this)
    Return 0
    Return 0
End Function
Function AudioContentTypeDataFactory__new_0%()
    Local this%
    AudioContentTypeDataFactory__clinit()
    this = jnew(jcid_AudioContentTypeDataFactory, jsize_AudioContentTypeDataFactory)
    AudioContentTypeDataFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_2c58b22fda66f225 "audio/sp-midi"
; jstr jls_35a58ae7fd52cba2 "audio/amr"
; jstr jls_3a347388770babe7 "audio/amr-wb"
; jstr jls_5828c7ae0ab599d1 "audio/midi"
; jstr jls_8bc097fdf25548aa "audio/x-wav"
; jstr jls_df4ff1f5219e332c "audio/x-tone-seq"


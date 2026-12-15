; jpackage org.allbinary.media.audio
; jclass NullClip extends Object implements Clip
Global NullClip__sinit% = 0
Global NullClip__sv_NULL_CONTROL% = 0
Function NullClip__sget_NULL_CONTROL%()
    NullClip__clinit()
    Return NullClip__sv_NULL_CONTROL
    Return 0
End Function
Function NullClip__sset_NULL_CONTROL%(v%)
    NullClip__clinit()
    NullClip__sv_NULL_CONTROL = v
    Return v
    Return 0
End Function
Function NullClip__clinit%()
    If (NullClip__sinit <> 0) Then
        Return 0
    EndIf
    NullClip__sinit = 1
    Object__clinit()
    NullClip__sv_NULL_CONTROL = NullJ2SEControl__new_1(jgetf_MUTE(BooleanControl__sget_Type()))
    Return 0
    Return 0
End Function
Function NullClip__initFields%(this%)
    Return 0
    Return 0
End Function
Function NullClip__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NullClip__initFields(this)
    Return 0
End Function
Function NullClip__new_0%()
    Local this%
    NullClip__clinit()
    this = jnew(jcid_NullClip, jsize_NullClip)
    NullClip__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NullClip__m_open_4__pOAII__xAudioFormat_byteA_int_int%(this%, p_format%, p_data%, p_offset%, p_bufferSize%)
    Local l_format%, l_data%, l_offset%, l_bufferSize%
    l_format = p_format
    l_data = p_data
    l_offset = p_offset
    l_bufferSize = p_bufferSize
    Return 0
    Return 0
End Function
Function NullClip__m_open_1__pO__xAudioInputStream%(this%, p_stream%)
    Local l_stream%
    l_stream = p_stream
    Return 0
    Return 0
End Function
Function NullClip__m_getFrameLength_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function NullClip__m_getMicrosecondLength_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function NullClip__m_setFramePosition_1__pI%(this%, p_frames%)
    Local l_frames%
    l_frames = p_frames
    Return 0
    Return 0
End Function
Function NullClip__m_setMicrosecondPosition_1__pL%(this%, p_microseconds%)
    Local l_microseconds%
    l_microseconds = p_microseconds
    Return 0
    Return 0
End Function
Function NullClip__m_setLoopPoints_2__pII%(this%, p_start%, p_end%)
    Local l_start%, l_end%
    l_start = p_start
    l_end = p_end
    Return 0
    Return 0
End Function
Function NullClip__m_loop_1__pI%(this%, p_count%)
    Local l_count%
    l_count = p_count
    Return 0
    Return 0
End Function
Function NullClip__m_drain_0%(this%)
    Return 0
    Return 0
End Function
Function NullClip__m_flush_0%(this%)
    Return 0
    Return 0
End Function
Function NullClip__m_start_0%(this%)
    Return 0
    Return 0
End Function
Function NullClip__m_stop_0%(this%)
    Return 0
    Return 0
End Function
Function NullClip__m_isRunning_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function NullClip__m_isActive_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function NullClip__m_getFormat_0%(this%)
    Return NullAudioFormat__sget_NULL_AUDIO_FORMAT()
    Return 0
    Return 0
End Function
Function NullClip__m_getBufferSize_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function NullClip__m_available_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function NullClip__m_getFramePosition_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function NullClip__m_getLongFramePosition_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function NullClip__m_getMicrosecondPosition_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function NullClip__m_getLevel_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function NullClip__m_getLineInfo_0%(this%)
    Return Info__new_2(jr_classOfObject(this), NullAudioFormat__sget_NULL_AUDIO_FORMAT())
    Return 0
    Return 0
End Function
Function NullClip__m_open_0%(this%)
    Return 0
    Return 0
End Function
Function NullClip__m_close_0%(this%)
    Return 0
    Return 0
End Function
Function NullClip__m_isOpen_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function NullClip__m_getControls_0%(this%)
    Return jr_newArray(0)
    Return 0
    Return 0
End Function
Function NullClip__m_isControlSupported_1__pO__xType%(this%, p_control%)
    Local l_control%
    l_control = p_control
    Return 0
    Return 0
    Return 0
End Function
Function NullClip__m_getControl_1__pO__xType%(this%, p_control%)
    Local l_control%
    l_control = p_control
    Return NullClip__sget_NULL_CONTROL()
    Return 0
    Return 0
End Function
Function NullClip__m_addLineListener_1__pO__xLineListener%(this%, p_listener%)
    Local l_listener%
    l_listener = p_listener
    Return 0
    Return 0
End Function
Function NullClip__m_removeLineListener_1__pO__xLineListener%(this%, p_listener%)
    Local l_listener%
    l_listener = p_listener
    Return 0
    Return 0
End Function


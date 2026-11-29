; jpackage org.allbinary.input.automation.log
; jclass FrameLog extends Object
; jfield FrameLog frame infoStringBuffer actionsStringBuffer
Global FrameLog__sinit% = 0
Global FrameLog__sv_frameBytes% = 0
Function FrameLog__sget_frameBytes%()
    FrameLog__clinit()
    Return FrameLog__sv_frameBytes
    Return 0
End Function
Function FrameLog__sset_frameBytes%(v%)
    FrameLog__clinit()
    FrameLog__sv_frameBytes = v
    Return v
    Return 0
End Function
Global FrameLog__sv_info% = 0
Function FrameLog__sget_info%()
    FrameLog__clinit()
    Return FrameLog__sv_info
    Return 0
End Function
Function FrameLog__sset_info%(v%)
    FrameLog__clinit()
    FrameLog__sv_info = v
    Return v
    Return 0
End Function
Global FrameLog__sv_actions% = 0
Function FrameLog__sget_actions%()
    FrameLog__clinit()
    Return FrameLog__sv_actions
    Return 0
End Function
Function FrameLog__sset_actions%(v%)
    FrameLog__clinit()
    FrameLog__sv_actions = v
    Return v
    Return 0
End Function
Function FrameLog__clinit%()
    If (FrameLog__sinit <> 0) Then
        Return 0
    EndIf
    FrameLog__sinit = 1
    Object__clinit()
    FrameLog__sv_frameBytes = jm_getBytes_0(jr_newString1(jr_str(jls_027c59e4070d137d)))
    FrameLog__sv_info = jm_getBytes_0(jr_newString1(jr_str(jls_016365b2701c0f8c)))
    FrameLog__sv_actions = jm_getBytes_0(jr_newString1(jr_str(jls_b6a2e8714dc7d8c0)))
    Return 0
    Return 0
End Function
Function FrameLog__initFields%(this%)
    FrameLog__uset_infoStringBuffer(this, StringMaker__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    FrameLog__uset_actionsStringBuffer(this, StringMaker__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FrameLog__init_1%(this%, p_frame%)
    Local l_frame%
    l_frame = p_frame
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    FrameLog__initFields(this)
    FrameLog__uset_frame(this, l_frame)
    Return 0
    Return 0
End Function
Function FrameLog__new_1%(p_frame%)
    Local this%
    FrameLog__clinit()
    this = jnew(jcid_FrameLog, jsize_FrameLog)
    FrameLog__init_1(this, p_frame)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function FrameLog__m_addInfo_1__pS%(this%, p_infoString%)
    Local l_infoString%
    l_infoString = p_infoString
    jm_append_1__hS(FrameLog__uget_infoStringBuffer(this), l_infoString)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FrameLog__m_addActions_1__pO%(this%, p_vectorOfStrings%)
    Local l_vectorOfStrings%, l_size%, l_index%, jfirst_N67990%
    l_vectorOfStrings = p_vectorOfStrings
    l_size = jm_size_0(l_vectorOfStrings)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N67990 = 1
    Repeat
        If (Not jfirst_N67990) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N67990 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        jm_addAction_1__hO(this, jm_get_1__hI(l_vectorOfStrings, l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FrameLog__m_addAction_1__pS%(this%, p_action%)
    Local l_action%
    l_action = p_action
    jm_append_1__hS(FrameLog__uget_actionsStringBuffer(this), l_action)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(FrameLog__uget_actionsStringBuffer(this), jgetf_NEW_LINE(CommonSeps__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FrameLog__m_write_0%(this%)
    Local l_filePathStringBuffer%, l_filePath%, l_fileOutputStream%
    l_filePathStringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_filePathStringBuffer, ImageOutputData__sget_SAVE_PATH())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_filePathStringBuffer, LongUtil__s_fillIn_1__hS(jm_toString_0(FrameLog__uget_frame(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_filePathStringBuffer, jr_str(jls_be4117b0c842c4be))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_filePath = jm_toString_0(l_filePathStringBuffer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_fileOutputStream = FileOutputStream__new_1(File__new_1(l_filePath))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_write_1__hA(l_fileOutputStream, FrameLog__sget_frameBytes())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_write_1__hU(l_fileOutputStream, jm_getBytes_0(jm_toString_0(FrameLog__u_getFrame_0(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_write_1__hC(l_fileOutputStream, 10)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_write_1__hA(l_fileOutputStream, FrameLog__sget_info())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_write_1__hU(l_fileOutputStream, jm_getBytes_0(jm_toString_0(FrameLog__uget_infoStringBuffer(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_write_1__hC(l_fileOutputStream, 10)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_write_1__hA(l_fileOutputStream, FrameLog__sget_actions())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_write_1__hU(l_fileOutputStream, jm_getBytes_0(jm_toString_0(FrameLog__uget_actionsStringBuffer(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_close_0(l_fileOutputStream)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FrameLog__m_getFrame_0%(this%)
    Return FrameLog__uget_frame(this)
    Return 0
    Return 0
End Function
; jstr jls_016365b2701c0f8c "Info: ~000A"
; jstr jls_027c59e4070d137d "Frame: "
; jstr jls_b6a2e8714dc7d8c0 "Actions: ~000A"
; jstr jls_be4117b0c842c4be ".txt"


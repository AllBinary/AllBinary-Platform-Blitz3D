; jpackage org.allbinary.graphics.j2me
; jclass GraphicsException extends Exception
; jfield GraphicsException logUtil guiLog
Global GraphicsException__sinit% = 0
Function GraphicsException__clinit%()
    If (GraphicsException__sinit <> 0) Then
        Return 0
    EndIf
    GraphicsException__sinit = 1
    Exception__clinit()
    Return 0
    Return 0
End Function
Function GraphicsException__initFields%(this%)
    GraphicsException__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GraphicsException__uset_guiLog(this, GuiLog__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GraphicsException__init_3%(this%, p_msg%, p_obj%, p_method%)
    Local l_msg%, l_obj%, l_method%, jt_0%, l_e%
    l_msg = p_msg
    l_obj = p_obj
    l_method = p_method
    Exception__init_1(this, l_msg)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GraphicsException__initFields(this)
    Repeat
        jm_showDialog_1__hS(GraphicsException__uget_guiLog(this), l_msg)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_4__hSOSO(GraphicsException__uget_logUtil(this), l_msg, l_obj, l_method, this)
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GraphicsException__new_3%(p_msg%, p_obj%, p_method%)
    Local this%
    GraphicsException__clinit()
    this = jnew(jcid_GraphicsException, jsize_GraphicsException)
    GraphicsException__init_3(this, p_msg, p_obj, p_method)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GraphicsException__init_b_3%(this%, p_msg%, p_className%, p_method%)
    Local l_msg%, l_className%, l_method%, jt_0%, l_e%
    l_msg = p_msg
    l_className = p_className
    l_method = p_method
    Exception__init_1(this, l_msg)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GraphicsException__initFields(this)
    Repeat
        jm_showDialog_1__hS(GraphicsException__uget_guiLog(this), l_msg)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_4__hSSSO(GraphicsException__uget_logUtil(this), l_msg, l_className, l_method, this)
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GraphicsException__new_b_3%(p_msg%, p_className%, p_method%)
    Local this%
    GraphicsException__clinit()
    this = jnew(jcid_GraphicsException, jsize_GraphicsException)
    GraphicsException__init_b_3(this, p_msg, p_className, p_method)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function


; jpackage org.allbinary.image
; jclass ImageTool extends Object
; jfield ImageTool logUtil
Global ImageTool__sinit% = 0
Function ImageTool__clinit%()
    If (ImageTool__sinit <> 0) Then
        Return 0
    EndIf
    ImageTool__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ImageTool__initFields%(this%)
    ImageTool__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageTool__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageTool__initFields(this)
    Return 0
    Return 0
End Function
Function ImageTool__new_0%()
    Local this%
    ImageTool__clinit()
    this = jnew(jcid_ImageTool, jsize_ImageTool)
    ImageTool__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageTool__s_main_1__pA%(p_args%)
    Local l_args%
    ImageTool__clinit()
    l_args = p_args
    EventQueue__s_invokeLater_1__hO(ImageTool_1__new_1(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass ImageTool_1 extends ARunnable
; jfield ImageTool_1 jouter
; jouter ImageTool_1 ImageTool
Function ImageTool_1__clinit%()
    Return 0
    Return 0
End Function
Function ImageTool_1__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageTool_1__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_ImageTool_1, jsize_ImageTool_1)
    ImageTool_1__uset_jouter(this, p_jouter)
    ARunnable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageTool_1__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageTool_1__m_run_0%(this%)
    Local l_logUtil%, l_commonStrings%, jt_0%, l_e%
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        jm_putF_3__hSOS(l_logUtil, jgetf_START(l_commonStrings), this, jgetf_RUN(l_commonStrings))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setVisible_1__hZ(ImageToolJFrame__new_0(), 1)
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
        jm_put_4__hSOSU(l_logUtil, jgetf_EXCEPTION(l_commonStrings), this, jgetf_RUN(l_commonStrings), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function


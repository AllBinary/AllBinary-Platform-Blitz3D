; jpackage org.allbinary.graphics.opengles.renderer
; jclass EmulatorCustomRenderer extends Object
; jfield EmulatorCustomRenderer logUtil commonStrings renderStrings
Global EmulatorCustomRenderer__sinit% = 0
Function EmulatorCustomRenderer__clinit%()
    If (EmulatorCustomRenderer__sinit <> 0) Then
        Return 0
    EndIf
    EmulatorCustomRenderer__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function EmulatorCustomRenderer__initFields%(this%)
    EmulatorCustomRenderer__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    EmulatorCustomRenderer__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    EmulatorCustomRenderer__uset_renderStrings(this, RendererStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function EmulatorCustomRenderer__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return EmulatorCustomRenderer__initFields(this)
    Return 0
End Function
Function EmulatorCustomRenderer__new_0%()
    Local this%
    EmulatorCustomRenderer__clinit()
    this = jnew(jcid_EmulatorCustomRenderer, jsize_EmulatorCustomRenderer)
    EmulatorCustomRenderer__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function EmulatorCustomRenderer__m_onSurfaceCreated_2__pOO%(this%, p_gl%, p_eglConfig%)
    Local l_gl%, l_eglConfig%, l_initEmulatorFactory%, l_WAIT_FOR_EMULATOR%, jt_0%, l_e%
    l_gl = p_gl
    l_eglConfig = p_eglConfig
    jm_putF_3__hSOS(EmulatorCustomRenderer__uget_logUtil(this), jgetf_START(EmulatorCustomRenderer__uget_commonStrings(this)), this, jgetf_ON_SURFACE_CREATED(EmulatorCustomRenderer__uget_renderStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_initEmulatorFactory = InitEmulatorFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isInitEmulator_0(l_initEmulatorFactory) = 0) Then
        Repeat
            l_WAIT_FOR_EMULATOR = jr_str(jls_0275fef74d1660f4)
            While (jm_isInitEmulator_0(l_initEmulatorFactory) = 0)
                PreLogUtil__s_put_3__hSOS(l_WAIT_FOR_EMULATOR, this, jgetf_ON_SURFACE_CREATED(EmulatorCustomRenderer__uget_renderStrings(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
                Thread__s_sleep_1__hI(180)
                If (jexc <> 0) Then
                    Exit
                EndIf
            Wend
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
            jm_put_4__hSOSU(EmulatorCustomRenderer__uget_logUtil(this), jgetf_EXCEPTION(EmulatorCustomRenderer__uget_commonStrings(this)), this, jgetf_ON_SURFACE_CREATED(EmulatorCustomRenderer__uget_renderStrings(this)), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_0275fef74d1660f4 "Waiting on Emulator Initialization"


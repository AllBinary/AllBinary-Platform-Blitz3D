; jpackage org.allbinary.thread
; jclass ThreadFactoryUtil extends Object
; jfield ThreadFactoryUtil logUtil
Global ThreadFactoryUtil__sinit% = 0
Global ThreadFactoryUtil__sv_instance% = 0
Function ThreadFactoryUtil__sget_instance%()
    ThreadFactoryUtil__clinit()
    Return ThreadFactoryUtil__sv_instance
    Return 0
End Function
Function ThreadFactoryUtil__sset_instance%(v%)
    ThreadFactoryUtil__clinit()
    ThreadFactoryUtil__sv_instance = v
    Return v
    Return 0
End Function
Function ThreadFactoryUtil__clinit%()
    If (ThreadFactoryUtil__sinit <> 0) Then
        Return 0
    EndIf
    ThreadFactoryUtil__sinit = 1
    Object__clinit()
    ThreadFactoryUtil__sv_instance = ThreadFactoryUtil__new_0()
    Return 0
    Return 0
End Function
Function ThreadFactoryUtil__initFields%(this%)
    ThreadFactoryUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ThreadFactoryUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ThreadFactoryUtil__initFields(this)
    Return 0
End Function
Function ThreadFactoryUtil__new_0%()
    Local this%
    ThreadFactoryUtil__clinit()
    this = jnew(jcid_ThreadFactoryUtil, jsize_ThreadFactoryUtil)
    ThreadFactoryUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ThreadFactoryUtil__s_getInstance_0%()
    ThreadFactoryUtil__clinit()
    Return ThreadFactoryUtil__sget_instance()
    Return 0
    Return 0
End Function
Function ThreadFactoryUtil__m_getInstanceGameCanvasRunnable_1__pO%(this%, p_runnable%)
    Local l_runnable%
    l_runnable = p_runnable
    Return jm_getInstanceType_2__hOI__xGameCanvasRunnableInterface_int(this, l_runnable, jm_getType_0(l_runnable))
    Return 0
    Return 0
End Function
Function ThreadFactoryUtil__m_getInstanceForRunnable_1__pO%(this%, p_runnable%)
    Local l_runnable%
    l_runnable = p_runnable
    Return jm_getInstanceType_2__hOI__xABRunnable_int(this, l_runnable, jm_getType_0(l_runnable))
    Return 0
    Return 0
End Function
Function ThreadFactoryUtil__m_getInstanceType_2__pOI%(this%, p_runnable%, p_type%)
    Local l_runnable%, l_type%, l_commonStrings%, jt_0%, l_demoGameSingleThreadStartRunnable%
    Local l_primaryThreadPool%, l_thread%
    l_runnable = p_runnable
    l_type = p_type
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (J2MEUtil__s_isHTML_0() <> 0) Then
        jt_0 = (l_type = DemoCanvas__sget_TYPE())
        If Not jt_0 Then
            jt_0 = (l_type = AllBinaryGameCanvas__sget_TYPE())
        EndIf
        If jt_0 Then
            l_demoGameSingleThreadStartRunnable = RunnableCanvasSingleThreadStartRunnable__new_1(l_runnable)
            If (jexc <> 0) Then
                Return 0
            EndIf
            PreLogUtil__s_put_3__hSOS(jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_ba5fddd6845a2f22)), jm_toString_1__hO__xRunnable(StringUtil__s_getInstance_0(), l_runnable))), this, jgetf_CONSTRUCTOR(l_commonStrings))
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_primaryThreadPool = PrimaryThreadPool__s_getInstance_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_runTask_1__hO__xRunnableCanvasSingleThreadStartRunnable(l_primaryThreadPool, l_demoGameSingleThreadStartRunnable)
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            PreLogUtil__s_put_3__hSOS(jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_a2be0f52501d0a61)), jm_toString_1__hO__xRunnable(StringUtil__s_getInstance_0(), l_runnable))), this, jgetf_CONSTRUCTOR(l_commonStrings))
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_primaryThreadPool = PrimaryThreadPool__s_getInstance_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_runTask_1__hO__xRunnable(l_primaryThreadPool, l_runnable)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    l_thread = Thread__new_2(l_runnable, jm_toString_0(l_runnable))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(ThreadFactoryUtil__uget_logUtil(this), jm_toString_0(l_thread), this, jgetf_CONSTRUCTOR(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_thread
    Return 0
    Return 0
End Function
Function ThreadFactoryUtil__m_start_1__pO%(this%, p_thread%)
    Local l_thread%
    l_thread = p_thread
    jm_start_0(l_thread)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_a2be0f52501d0a61 "Using Pseudo Thread for Runnable under PlayN/HTML5: "
; jstr jls_ba5fddd6845a2f22 "Using Pseudo Thread for DemoCanvas/AllBinaryGameCanvas under PlayN/HTML5: "


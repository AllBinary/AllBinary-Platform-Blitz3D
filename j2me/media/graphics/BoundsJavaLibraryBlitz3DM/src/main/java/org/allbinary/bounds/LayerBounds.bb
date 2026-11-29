; jpackage org.allbinary.bounds
; jclass LayerBounds extends Object implements BoundsChangeEventListener
; jfield LayerBounds logUtil rectangle
Global LayerBounds__sinit% = 0
Function LayerBounds__clinit%()
    If (LayerBounds__sinit <> 0) Then
        Return 0
    EndIf
    LayerBounds__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function LayerBounds__initFields%(this%)
    LayerBounds__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LayerBounds__init_1%(this%, p_rectangle%)
    Local l_rectangle%
    l_rectangle = p_rectangle
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LayerBounds__initFields(this)
    LayerBounds__uset_rectangle(this, l_rectangle)
    Return 0
    Return 0
End Function
Function LayerBounds__new_1%(p_rectangle%)
    Local this%
    LayerBounds__clinit()
    this = jnew(jcid_LayerBounds, jsize_LayerBounds)
    LayerBounds__init_1(this, p_rectangle)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LayerBounds__m_getRectangleP_0%(this%)
    Return LayerBounds__uget_rectangle(this)
    Return 0
    Return 0
End Function
Function LayerBounds__m_visit_1__pO%(this%, p_boundsVisitorInterface%)
    Local l_boundsVisitorInterface%
    l_boundsVisitorInterface = p_boundsVisitorInterface
    Return 0
    Return 0
End Function
Function LayerBounds__m_onEvent_1__pO%(this%, p_eventObject%)
    Local l_eventObject%
    l_eventObject = p_eventObject
    ForcedLogUtil__s_log_2__hSO(jgetf_PERFORMANCE_MESSAGE(EventStrings__s_getInstance_0()), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LayerBounds__m_onBoundsChangeEvent_1__pO%(this%, p_boundsChangeEvent%)
    Local l_boundsChangeEvent%
    l_boundsChangeEvent = p_boundsChangeEvent
    LayerBounds__uset_rectangle(this, jm_getRectangle_0(l_boundsChangeEvent))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function


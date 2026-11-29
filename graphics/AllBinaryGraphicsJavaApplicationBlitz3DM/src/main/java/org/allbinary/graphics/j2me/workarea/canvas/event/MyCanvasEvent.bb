; jpackage org.allbinary.graphics.j2me.workarea.canvas.event
; jclass MyCanvasEvent extends EventObject
Global MyCanvasEvent__sinit% = 0
Function MyCanvasEvent__clinit%()
    If (MyCanvasEvent__sinit <> 0) Then
        Return 0
    EndIf
    MyCanvasEvent__sinit = 1
    EventObject__clinit()
    Return 0
    Return 0
End Function
Function MyCanvasEvent__initFields%(this%)
    Return 0
    Return 0
End Function
Function MyCanvasEvent__init_1%(this%, p_source%)
    Local l_source%
    l_source = p_source
    EventObject__init_1(this, l_source)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyCanvasEvent__initFields(this)
    Return 0
    Return 0
End Function
Function MyCanvasEvent__new_1%(p_source%)
    Local this%
    MyCanvasEvent__clinit()
    this = jnew(jcid_MyCanvasEvent, jsize_MyCanvasEvent)
    MyCanvasEvent__init_1(this, p_source)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MyCanvasEvent__m_getSource_0%(this%)
    Return EventObject__m_getSource_0(this)
    Return 0
    Return 0
End Function
Function MyCanvasEvent__m_toString_0%(this%)
    Return EventObject__m_toString_0(this)
    Return 0
    Return 0
End Function
Function MyCanvasEvent__m_getCommand_0%(this%)
    Local l_myEventSource%
    l_myEventSource = jm_getSource_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_getCommand_0(l_myEventSource)
    Return 0
    Return 0
End Function
Function MyCanvasEvent__m_getTreeNode_0%(this%)
    Local l_myEventSource%
    l_myEventSource = jm_getSource_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_getTreeNode_0(l_myEventSource)
    Return 0
    Return 0
End Function
Function MyCanvasEvent__m_getAngle_0%(this%)
    Local l_myEventSource%
    l_myEventSource = jm_getSource_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_getAngle_0(l_myEventSource)
    Return 0
    Return 0
End Function


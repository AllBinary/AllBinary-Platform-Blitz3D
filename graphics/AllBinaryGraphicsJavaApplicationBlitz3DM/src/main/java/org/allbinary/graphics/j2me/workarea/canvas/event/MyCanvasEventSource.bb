; jpackage org.allbinary.graphics.j2me.workarea.canvas.event
; jclass MyCanvasEventSource extends Object
; jfield MyCanvasEventSource command treeNode angle
Global MyCanvasEventSource__sinit% = 0
Function MyCanvasEventSource__clinit%()
    If (MyCanvasEventSource__sinit <> 0) Then
        Return 0
    EndIf
    MyCanvasEventSource__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function MyCanvasEventSource__initFields%(this%)
    MyCanvasEventSource__uset_angle(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MyCanvasEventSource__init_2%(this%, p_command%, p_treeNode%)
    Local l_command%, l_treeNode%
    l_command = p_command
    l_treeNode = p_treeNode
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyCanvasEventSource__initFields(this)
    MyCanvasEventSource__uset_command(this, l_command)
    MyCanvasEventSource__uset_treeNode(this, l_treeNode)
    Return 0
    Return 0
End Function
Function MyCanvasEventSource__new_2%(p_command%, p_treeNode%)
    Local this%
    MyCanvasEventSource__clinit()
    this = jnew(jcid_MyCanvasEventSource, jsize_MyCanvasEventSource)
    MyCanvasEventSource__init_2(this, p_command, p_treeNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MyCanvasEventSource__init_3%(this%, p_command%, p_angle%, p_treeNode%)
    Local l_command%, l_angle%, l_treeNode%
    l_command = p_command
    l_angle = p_angle
    l_treeNode = p_treeNode
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyCanvasEventSource__initFields(this)
    MyCanvasEventSource__uset_command(this, l_command)
    MyCanvasEventSource__uset_treeNode(this, l_treeNode)
    jm_setAngle_1__hD(this, l_angle)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MyCanvasEventSource__new_3%(p_command%, p_angle%, p_treeNode%)
    Local this%
    MyCanvasEventSource__clinit()
    this = jnew(jcid_MyCanvasEventSource, jsize_MyCanvasEventSource)
    MyCanvasEventSource__init_3(this, p_command, p_angle, p_treeNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MyCanvasEventSource__m_getCommand_0%(this%)
    Return MyCanvasEventSource__uget_command(this)
    Return 0
    Return 0
End Function
Function MyCanvasEventSource__m_getTreeNode_0%(this%)
    Return MyCanvasEventSource__uget_treeNode(this)
    Return 0
    Return 0
End Function
Function MyCanvasEventSource__m_getAngle_0%(this%)
    Return MyCanvasEventSource__uget_angle(this)
    Return 0
    Return 0
End Function
Function MyCanvasEventSource__m_setAngle_1__pD%(this%, p_angle%)
    Local l_angle%
    l_angle = p_angle
    MyCanvasEventSource__uset_angle(this, l_angle)
    Return 0
    Return 0
End Function


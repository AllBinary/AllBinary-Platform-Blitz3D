; jpackage org.allbinary.graphics.j2me.workarea.tools.event
; jclass MyGraphicItemEventSource extends Object
; jfield MyGraphicItemEventSource command treeNode angle
Global MyGraphicItemEventSource__sinit% = 0
Function MyGraphicItemEventSource__clinit%()
    If (MyGraphicItemEventSource__sinit <> 0) Then
        Return 0
    EndIf
    MyGraphicItemEventSource__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function MyGraphicItemEventSource__initFields%(this%)
    MyGraphicItemEventSource__uset_angle(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MyGraphicItemEventSource__init_2%(this%, p_command%, p_treeNode%)
    Local l_command%, l_treeNode%
    l_command = p_command
    l_treeNode = p_treeNode
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyGraphicItemEventSource__initFields(this)
    MyGraphicItemEventSource__uset_command(this, l_command)
    MyGraphicItemEventSource__uset_treeNode(this, l_treeNode)
    Return 0
    Return 0
End Function
Function MyGraphicItemEventSource__new_2%(p_command%, p_treeNode%)
    Local this%
    MyGraphicItemEventSource__clinit()
    this = jnew(jcid_MyGraphicItemEventSource, jsize_MyGraphicItemEventSource)
    MyGraphicItemEventSource__init_2(this, p_command, p_treeNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MyGraphicItemEventSource__init_3%(this%, p_command%, p_angle%, p_treeNode%)
    Local l_command%, l_angle%, l_treeNode%
    l_command = p_command
    l_angle = p_angle
    l_treeNode = p_treeNode
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyGraphicItemEventSource__initFields(this)
    MyGraphicItemEventSource__uset_command(this, l_command)
    MyGraphicItemEventSource__uset_treeNode(this, l_treeNode)
    jm_setAngle_1__hD(this, l_angle)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MyGraphicItemEventSource__new_3%(p_command%, p_angle%, p_treeNode%)
    Local this%
    MyGraphicItemEventSource__clinit()
    this = jnew(jcid_MyGraphicItemEventSource, jsize_MyGraphicItemEventSource)
    MyGraphicItemEventSource__init_3(this, p_command, p_angle, p_treeNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MyGraphicItemEventSource__m_getCommand_0%(this%)
    Return MyGraphicItemEventSource__uget_command(this)
    Return 0
    Return 0
End Function
Function MyGraphicItemEventSource__m_getTreeNode_0%(this%)
    Return MyGraphicItemEventSource__uget_treeNode(this)
    Return 0
    Return 0
End Function
Function MyGraphicItemEventSource__m_getAngle_0%(this%)
    Return MyGraphicItemEventSource__uget_angle(this)
    Return 0
    Return 0
End Function
Function MyGraphicItemEventSource__m_setAngle_1__pD%(this%, p_angle%)
    Local l_angle%
    l_angle = p_angle
    MyGraphicItemEventSource__uset_angle(this, l_angle)
    Return 0
    Return 0
End Function


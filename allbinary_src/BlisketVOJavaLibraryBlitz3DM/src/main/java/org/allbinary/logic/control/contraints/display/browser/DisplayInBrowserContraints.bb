; jpackage org.allbinary.logic.control.contraints.display.browser
; jclass DisplayInBrowserContraints extends Object implements DisplayInBrowserContraintsInterface
; jfield DisplayInBrowserContraints frameable mountable quickFrameable mountedLink
Global DisplayInBrowserContraints__sinit% = 0
Function DisplayInBrowserContraints__clinit%()
    If (DisplayInBrowserContraints__sinit <> 0) Then
        Return 0
    EndIf
    DisplayInBrowserContraints__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function DisplayInBrowserContraints__initFields%(this%)
    Return 0
    Return 0
End Function
Function DisplayInBrowserContraints__init_1%(this%, p_node%)
    Local l_node%
    l_node = p_node
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DisplayInBrowserContraints__initFields(this)
    Return 0
    Return 0
End Function
Function DisplayInBrowserContraints__new_1%(p_node%)
    Local this%
    DisplayInBrowserContraints__clinit()
    this = jnew(jcid_DisplayInBrowserContraints, jsize_DisplayInBrowserContraints)
    DisplayInBrowserContraints__init_1(this, p_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DisplayInBrowserContraints__m_isMountable_0%(this%)
    Return DisplayInBrowserContraints__uget_mountable(this)
    Return 0
    Return 0
End Function
Function DisplayInBrowserContraints__m_setMountable_1__pZ%(this%, p_mountable%)
    Local l_mountable%
    l_mountable = p_mountable
    DisplayInBrowserContraints__uset_mountable(this, l_mountable)
    Return 0
    Return 0
End Function
Function DisplayInBrowserContraints__m_isFrameable_0%(this%)
    Return DisplayInBrowserContraints__uget_frameable(this)
    Return 0
    Return 0
End Function
Function DisplayInBrowserContraints__m_setFrameable_1__pZ%(this%, p_frameable%)
    Local l_frameable%
    l_frameable = p_frameable
    DisplayInBrowserContraints__uset_frameable(this, l_frameable)
    Return 0
    Return 0
End Function
Function DisplayInBrowserContraints__m_isQuickFrameable_0%(this%)
    Return DisplayInBrowserContraints__uget_quickFrameable(this)
    Return 0
    Return 0
End Function
Function DisplayInBrowserContraints__m_setQuickFrameable_1__pZ%(this%, p_quickFrameable%)
    Local l_quickFrameable%
    l_quickFrameable = p_quickFrameable
    DisplayInBrowserContraints__uset_quickFrameable(this, l_quickFrameable)
    Return 0
    Return 0
End Function
Function DisplayInBrowserContraints__m_getMountedLink_0%(this%)
    Return DisplayInBrowserContraints__uget_mountedLink(this)
    Return 0
    Return 0
End Function
Function DisplayInBrowserContraints__m_setMountedLink_1__pS%(this%, p_mountedLink%)
    Local l_mountedLink%
    l_mountedLink = p_mountedLink
    DisplayInBrowserContraints__uset_mountedLink(this, l_mountedLink)
    Return 0
    Return 0
End Function


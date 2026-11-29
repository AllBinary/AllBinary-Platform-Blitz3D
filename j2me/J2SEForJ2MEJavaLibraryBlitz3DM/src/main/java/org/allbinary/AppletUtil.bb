; jpackage org.allbinary
; jclass AppletUtil extends Object
Global AppletUtil__sinit% = 0
Global AppletUtil__sv_applet% = 0
Function AppletUtil__sget_applet%()
    AppletUtil__clinit()
    Return AppletUtil__sv_applet
    Return 0
End Function
Function AppletUtil__sset_applet%(v%)
    AppletUtil__clinit()
    AppletUtil__sv_applet = v
    Return v
    Return 0
End Function
Function AppletUtil__clinit%()
    If (AppletUtil__sinit <> 0) Then
        Return 0
    EndIf
    AppletUtil__sinit = 1
    Object__clinit()
    AppletUtil__sv_applet = 0
    Return 0
    Return 0
End Function
Function AppletUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function AppletUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AppletUtil__initFields(this)
    Return 0
    Return 0
End Function
Function AppletUtil__new_0%()
    Local this%
    AppletUtil__clinit()
    this = jnew(jcid_AppletUtil, jsize_AppletUtil)
    AppletUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AppletUtil__s_setApplet_0%()
    AppletUtil__clinit()
    AppletUtil__sset_applet(1)
    Return 0
    Return 0
End Function
Function AppletUtil__s_isAppletLoader_1__pO%(p_anyType%)
    Local l_anyType%
    AppletUtil__clinit()
    l_anyType = p_anyType
    Return AppletUtil__sget_applet()
    Return 0
    Return 0
End Function


; jpackage org.allbinary.logic.system.loader
; jclass WebappClassLoaderInfo extends Object
Global WebappClassLoaderInfo__sinit% = 0
Global WebappClassLoaderInfo__sv_classLoader% = 0
Function WebappClassLoaderInfo__sget_classLoader%()
    WebappClassLoaderInfo__clinit()
    Return WebappClassLoaderInfo__sv_classLoader
    Return 0
End Function
Function WebappClassLoaderInfo__sset_classLoader%(v%)
    WebappClassLoaderInfo__clinit()
    WebappClassLoaderInfo__sv_classLoader = v
    Return v
    Return 0
End Function
Function WebappClassLoaderInfo__clinit%()
    If (WebappClassLoaderInfo__sinit <> 0) Then
        Return 0
    EndIf
    WebappClassLoaderInfo__sinit = 1
    Object__clinit()
    WebappClassLoaderInfo__sv_classLoader = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function WebappClassLoaderInfo__initFields%(this%)
    Return 0
    Return 0
End Function
Function WebappClassLoaderInfo__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    WebappClassLoaderInfo__initFields(this)
    Return 0
    Return 0
End Function
Function WebappClassLoaderInfo__new_0%()
    Local this%
    WebappClassLoaderInfo__clinit()
    this = jnew(jcid_WebappClassLoaderInfo, jsize_WebappClassLoaderInfo)
    WebappClassLoaderInfo__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function WebappClassLoaderInfo__s_setLoader_1__pO%(p_classLoader%)
    Local l_classLoader%
    WebappClassLoaderInfo__clinit()
    l_classLoader = p_classLoader
    WebappClassLoaderInfo__sset_classLoader(l_classLoader)
    Return 0
    Return 0
End Function
Function WebappClassLoaderInfo__s_getLoader_0%()
    WebappClassLoaderInfo__clinit()
    Return WebappClassLoaderInfo__sget_classLoader()
    Return 0
    Return 0
End Function


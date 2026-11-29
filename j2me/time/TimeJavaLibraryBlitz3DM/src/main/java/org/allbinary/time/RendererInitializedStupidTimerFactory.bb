; jpackage org.allbinary.time
; jclass RendererInitializedStupidTimerFactory extends Object
Global RendererInitializedStupidTimerFactory__sinit% = 0
Global RendererInitializedStupidTimerFactory__sv_instance% = 0
Function RendererInitializedStupidTimerFactory__sget_instance%()
    RendererInitializedStupidTimerFactory__clinit()
    Return RendererInitializedStupidTimerFactory__sv_instance
    Return 0
End Function
Function RendererInitializedStupidTimerFactory__sset_instance%(v%)
    RendererInitializedStupidTimerFactory__clinit()
    RendererInitializedStupidTimerFactory__sv_instance = v
    Return v
    Return 0
End Function
Function RendererInitializedStupidTimerFactory__clinit%()
    If (RendererInitializedStupidTimerFactory__sinit <> 0) Then
        Return 0
    EndIf
    RendererInitializedStupidTimerFactory__sinit = 1
    Object__clinit()
    RendererInitializedStupidTimerFactory__sv_instance = StupidTimer__new_0()
    Return 0
    Return 0
End Function
Function RendererInitializedStupidTimerFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function RendererInitializedStupidTimerFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return RendererInitializedStupidTimerFactory__initFields(this)
    Return 0
End Function
Function RendererInitializedStupidTimerFactory__new_0%()
    Local this%
    RendererInitializedStupidTimerFactory__clinit()
    this = jnew(jcid_RendererInitializedStupidTimerFactory, jsize_RendererInitializedStupidTimerFactory)
    RendererInitializedStupidTimerFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RendererInitializedStupidTimerFactory__s_getInstance_0%()
    RendererInitializedStupidTimerFactory__clinit()
    Return RendererInitializedStupidTimerFactory__sget_instance()
    Return 0
    Return 0
End Function


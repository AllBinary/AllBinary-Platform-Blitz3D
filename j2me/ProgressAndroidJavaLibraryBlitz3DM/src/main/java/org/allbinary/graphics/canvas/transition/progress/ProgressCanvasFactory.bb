; jpackage org.allbinary.graphics.canvas.transition.progress
; jclass ProgressCanvasFactory extends Object
Global ProgressCanvasFactory__sinit% = 0
Global ProgressCanvasFactory__sv_PROGRESS_FORM_SCREEN% = 0
Function ProgressCanvasFactory__sget_PROGRESS_FORM_SCREEN%()
    ProgressCanvasFactory__clinit()
    Return ProgressCanvasFactory__sv_PROGRESS_FORM_SCREEN
    Return 0
End Function
Function ProgressCanvasFactory__sset_PROGRESS_FORM_SCREEN%(v%)
    ProgressCanvasFactory__clinit()
    ProgressCanvasFactory__sv_PROGRESS_FORM_SCREEN = v
    Return v
    Return 0
End Function
Function ProgressCanvasFactory__clinit%()
    If (ProgressCanvasFactory__sinit <> 0) Then
        Return 0
    EndIf
    ProgressCanvasFactory__sinit = 1
    Object__clinit()
    ProgressCanvasFactory__sv_PROGRESS_FORM_SCREEN = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function ProgressCanvasFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function ProgressCanvasFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ProgressCanvasFactory__initFields(this)
    Return 0
End Function
Function ProgressCanvasFactory__new_0%()
    Local this%
    ProgressCanvasFactory__clinit()
    this = jnew(jcid_ProgressCanvasFactory, jsize_ProgressCanvasFactory)
    ProgressCanvasFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ProgressCanvasFactory__s_getInstance_0%()
    ProgressCanvasFactory__clinit()
    If (ProgressCanvasFactory__sget_PROGRESS_FORM_SCREEN() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        ProgressCanvasFactory__sset_PROGRESS_FORM_SCREEN(AndroidBasicTitleProgressBar__new_3(jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), jgetf_BLACK(BasicColorFactory__s_getInstance_0()), jgetf_WHITE(BasicColorFactory__s_getInstance_0())))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return ProgressCanvasFactory__sget_PROGRESS_FORM_SCREEN()
    Return 0
    Return 0
End Function
Function ProgressCanvasFactory__s_getLazyInstance_0%()
    ProgressCanvasFactory__clinit()
    Return NullPaintable__s_getInstance_0()
    Return 0
    Return 0
End Function


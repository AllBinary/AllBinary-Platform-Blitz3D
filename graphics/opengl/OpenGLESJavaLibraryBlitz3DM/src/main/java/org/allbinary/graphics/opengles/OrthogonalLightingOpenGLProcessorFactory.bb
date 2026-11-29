; jpackage org.allbinary.graphics.opengles
; jclass OrthogonalLightingOpenGLProcessorFactory extends Object
; jfield OrthogonalLightingOpenGLProcessorFactory sceneLightingOrthogonalModeOpenGLProcessor sceneLightsOrthogonalModeOpenGLProcessor
Global OrthogonalLightingOpenGLProcessorFactory__sinit% = 0
Global OrthogonalLightingOpenGLProcessorFactory__sv_instance% = 0
Function OrthogonalLightingOpenGLProcessorFactory__sget_instance%()
    OrthogonalLightingOpenGLProcessorFactory__clinit()
    Return OrthogonalLightingOpenGLProcessorFactory__sv_instance
    Return 0
End Function
Function OrthogonalLightingOpenGLProcessorFactory__sset_instance%(v%)
    OrthogonalLightingOpenGLProcessorFactory__clinit()
    OrthogonalLightingOpenGLProcessorFactory__sv_instance = v
    Return v
    Return 0
End Function
Function OrthogonalLightingOpenGLProcessorFactory__clinit%()
    If (OrthogonalLightingOpenGLProcessorFactory__sinit <> 0) Then
        Return 0
    EndIf
    OrthogonalLightingOpenGLProcessorFactory__sinit = 1
    Object__clinit()
    OrthogonalLightingOpenGLProcessorFactory__sv_instance = OrthogonalLightingOpenGLProcessorFactory__new_0()
    Return 0
    Return 0
End Function
Function OrthogonalLightingOpenGLProcessorFactory__initFields%(this%)
    OrthogonalLightingOpenGLProcessorFactory__uset_sceneLightingOrthogonalModeOpenGLProcessor(this, NullOpenGLProcessorFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrthogonalLightingOpenGLProcessorFactory__uset_sceneLightsOrthogonalModeOpenGLProcessor(this, NullOpenGLProcessorFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OrthogonalLightingOpenGLProcessorFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return OrthogonalLightingOpenGLProcessorFactory__initFields(this)
    Return 0
End Function
Function OrthogonalLightingOpenGLProcessorFactory__new_0%()
    Local this%
    OrthogonalLightingOpenGLProcessorFactory__clinit()
    this = jnew(jcid_OrthogonalLightingOpenGLProcessorFactory, jsize_OrthogonalLightingOpenGLProcessorFactory)
    OrthogonalLightingOpenGLProcessorFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OrthogonalLightingOpenGLProcessorFactory__s_getInstance_0%()
    OrthogonalLightingOpenGLProcessorFactory__clinit()
    Return OrthogonalLightingOpenGLProcessorFactory__sget_instance()
    Return 0
    Return 0
End Function


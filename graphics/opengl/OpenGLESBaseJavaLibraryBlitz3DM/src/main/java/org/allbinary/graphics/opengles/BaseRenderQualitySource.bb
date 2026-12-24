; jpackage org.allbinary.graphics.opengles
; jclass BaseRenderQualitySource extends Object implements RenderQualitySource
Global BaseRenderQualitySource__sinit% = 0
Function BaseRenderQualitySource__clinit%()
    If (BaseRenderQualitySource__sinit <> 0) Then
        Return 0
    EndIf
    BaseRenderQualitySource__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BaseRenderQualitySource__initFields%(this%)
    Return 0
    Return 0
End Function
Function BaseRenderQualitySource__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return BaseRenderQualitySource__initFields(this)
    Return 0
End Function
Function BaseRenderQualitySource__new_0%()
    Local this%
    BaseRenderQualitySource__clinit()
    this = jnew(jcid_BaseRenderQualitySource, jsize_BaseRenderQualitySource)
    BaseRenderQualitySource__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BaseRenderQualitySource__m_scene_0%(this%)
    Return FrameQuality__sget_NONE()
    Return 0
    Return 0
End Function
Function BaseRenderQualitySource__m_targetMs_0%(this%)
    Return 33
    Return 0
    Return 0
End Function


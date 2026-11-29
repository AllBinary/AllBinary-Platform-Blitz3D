; jpackage org.allbinary.graphics.opengles.shader
; jclass NullOpenGLTextureProcessor extends Object
Global NullOpenGLTextureProcessor__sinit% = 0
Global NullOpenGLTextureProcessor__sv_instance% = 0
Function NullOpenGLTextureProcessor__sget_instance%()
    NullOpenGLTextureProcessor__clinit()
    Return NullOpenGLTextureProcessor__sv_instance
    Return 0
End Function
Function NullOpenGLTextureProcessor__sset_instance%(v%)
    NullOpenGLTextureProcessor__clinit()
    NullOpenGLTextureProcessor__sv_instance = v
    Return v
    Return 0
End Function
Function NullOpenGLTextureProcessor__clinit%()
    If (NullOpenGLTextureProcessor__sinit <> 0) Then
        Return 0
    EndIf
    NullOpenGLTextureProcessor__sinit = 1
    Object__clinit()
    NullOpenGLTextureProcessor__sv_instance = OpenGLObject3dProcessor__new_0()
    Return 0
    Return 0
End Function
Function NullOpenGLTextureProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function NullOpenGLTextureProcessor__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NullOpenGLTextureProcessor__initFields(this)
    Return 0
End Function
Function NullOpenGLTextureProcessor__new_0%()
    Local this%
    NullOpenGLTextureProcessor__clinit()
    this = jnew(jcid_NullOpenGLTextureProcessor, jsize_NullOpenGLTextureProcessor)
    NullOpenGLTextureProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NullOpenGLTextureProcessor__s_getInstance_0%()
    NullOpenGLTextureProcessor__clinit()
    Return NullOpenGLTextureProcessor__sget_instance()
    Return 0
    Return 0
End Function


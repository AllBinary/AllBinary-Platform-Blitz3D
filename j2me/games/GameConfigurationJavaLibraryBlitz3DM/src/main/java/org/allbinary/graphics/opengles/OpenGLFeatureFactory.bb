; jpackage org.allbinary.graphics.opengles
; jclass OpenGLFeatureFactory extends Object
; jfield OpenGLFeatureFactory OPENGL_OPTIONS OPENGL OPENGL_SURFACE_VIEW OPENGL_2D OPENGL_3D OPENGL_2D_AND_3D OPENGL_AUTO_SELECT OPENGL_MINIMUM OPENGL_AS_GAME_THREAD OPENGL_AND_GAME_HAVE_DIFFERENT_THREADS IMAGE_COLOR_DEPTH_4444 IMAGE_COLOR_DEPTH_8888 IMAGE_COLOR_DEPTH_565 OPENGL_COLOR_DEPTH_4444 OPENGL_COLOR_DEPTH_8888 OPENGL_COLOR_DEPTH_565 OPENGL_DRAW_TEXTURE OPENGL_VERTEX_BUFFER_OBJECT OPENGL_SIMPLE_OBJECT3D_PROCESSOR OPENGL_COMPLEX_OBJECT3D_PROCESSOR OPENGL_SIMPLE_TEXTURE_PROCESSOR OPENGL_COMPLEX_TEXTURE_PROCESSOR
Global OpenGLFeatureFactory__sinit% = 0
Global OpenGLFeatureFactory__sv_instance% = 0
Function OpenGLFeatureFactory__sget_instance%()
    OpenGLFeatureFactory__clinit()
    Return OpenGLFeatureFactory__sv_instance
    Return 0
End Function
Function OpenGLFeatureFactory__sset_instance%(v%)
    OpenGLFeatureFactory__clinit()
    OpenGLFeatureFactory__sv_instance = v
    Return v
    Return 0
End Function
Function OpenGLFeatureFactory__clinit%()
    If (OpenGLFeatureFactory__sinit <> 0) Then
        Return 0
    EndIf
    OpenGLFeatureFactory__sinit = 1
    Object__clinit()
    OpenGLFeatureFactory__sv_instance = OpenGLFeatureFactory__new_0()
    Return 0
    Return 0
End Function
Function OpenGLFeatureFactory__initFields%(this%)
    OpenGLFeatureFactory__uset_OPENGL_OPTIONS(this, OpenGLFeature__new_1(jr_str(jls_2c972e8c15a02808)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLFeatureFactory__uset_OPENGL(this, OpenGLFeature__new_1(jr_str(jls_760716b590ee7c0a)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLFeatureFactory__uset_OPENGL_SURFACE_VIEW(this, OpenGLFeature__new_1(jr_str(jls_aebc6c5d786983dd)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLFeatureFactory__uset_OPENGL_2D(this, OpenGLFeature__new_1(jr_str(jls_6e9e23b174d3fcb5)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLFeatureFactory__uset_OPENGL_3D(this, OpenGLFeature__new_1(jr_str(jls_29ca54718f7e74de)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLFeatureFactory__uset_OPENGL_2D_AND_3D(this, OpenGLFeature__new_1(jr_str(jls_03e5992f0768168c)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLFeatureFactory__uset_OPENGL_AUTO_SELECT(this, OpenGLFeature__new_1(jr_str(jls_28f5b0836a51e00b)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLFeatureFactory__uset_OPENGL_MINIMUM(this, OpenGLFeature__new_1(jr_str(jls_a1d0ec6d56f8833a)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLFeatureFactory__uset_OPENGL_AS_GAME_THREAD(this, OpenGLFeature__new_1(jr_str(jls_88268ee9264e7f73)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLFeatureFactory__uset_OPENGL_AND_GAME_HAVE_DIFFERENT_THREADS(this, OpenGLFeature__new_1(jr_str(jls_3c291dcef7df2c9b)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLFeatureFactory__uset_IMAGE_COLOR_DEPTH_4444(this, OpenGLFeature__new_1(jr_str(jls_dbc4d84bfcfe2284)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLFeatureFactory__uset_IMAGE_COLOR_DEPTH_8888(this, OpenGLFeature__new_1(jr_str(jls_cf79ae6addba60ad)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLFeatureFactory__uset_IMAGE_COLOR_DEPTH_565(this, OpenGLFeature__new_1(jr_str(jls_cbcb58ac2e496207)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLFeatureFactory__uset_OPENGL_COLOR_DEPTH_4444(this, OpenGLFeature__new_1(jr_str(jls_dbc4d84bfcfe2284)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLFeatureFactory__uset_OPENGL_COLOR_DEPTH_8888(this, OpenGLFeature__new_1(jr_str(jls_cf79ae6addba60ad)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLFeatureFactory__uset_OPENGL_COLOR_DEPTH_565(this, OpenGLFeature__new_1(jr_str(jls_cbcb58ac2e496207)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLFeatureFactory__uset_OPENGL_DRAW_TEXTURE(this, OpenGLFeature__new_1(jr_str(jls_4648d5f1f7ab337c)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLFeatureFactory__uset_OPENGL_VERTEX_BUFFER_OBJECT(this, OpenGLFeature__new_1(jr_str(jls_cc1b2cab2694ab30)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLFeatureFactory__uset_OPENGL_SIMPLE_OBJECT3D_PROCESSOR(this, OpenGLFeature__new_1(jr_str(jls_5e1fc7f651e114fb)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLFeatureFactory__uset_OPENGL_COMPLEX_OBJECT3D_PROCESSOR(this, OpenGLFeature__new_1(jr_str(jls_084d2d9f929e6cbb)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLFeatureFactory__uset_OPENGL_SIMPLE_TEXTURE_PROCESSOR(this, OpenGLFeature__new_1(jr_str(jls_6b27a5027856ff1f)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLFeatureFactory__uset_OPENGL_COMPLEX_TEXTURE_PROCESSOR(this, OpenGLFeature__new_1(jr_str(jls_e39db891c3314376)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLFeatureFactory__s_getInstance_0%()
    OpenGLFeatureFactory__clinit()
    Return OpenGLFeatureFactory__sget_instance()
    Return 0
    Return 0
End Function
Function OpenGLFeatureFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLFeatureFactory__initFields(this)
    Return 0
    Return 0
End Function
Function OpenGLFeatureFactory__new_0%()
    Local this%
    OpenGLFeatureFactory__clinit()
    this = jnew(jcid_OpenGLFeatureFactory, jsize_OpenGLFeatureFactory)
    OpenGLFeatureFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_03e5992f0768168c "OpenGL 2D/3D"
; jstr jls_084d2d9f929e6cbb "Complex Object3d Processor"
; jstr jls_28f5b0836a51e00b "Auto Select"
; jstr jls_29ca54718f7e74de "OpenGL 3D"
; jstr jls_2c972e8c15a02808 "OpenGL Options"
; jstr jls_3c291dcef7df2c9b "As different threads"
; jstr jls_4648d5f1f7ab337c "GL_OES_draw_texture"
; jstr jls_5e1fc7f651e114fb "Simple Object3d Processor"
; jstr jls_6b27a5027856ff1f "Simple Texture Processor"
; jstr jls_6e9e23b174d3fcb5 "OpenGL 2D"
; jstr jls_760716b590ee7c0a "OpenGL"
; jstr jls_88268ee9264e7f73 "As game thread"
; jstr jls_a1d0ec6d56f8833a "Minimum"
; jstr jls_aebc6c5d786983dd "GLSurfaceView"
; jstr jls_cbcb58ac2e496207 "565"
; jstr jls_cc1b2cab2694ab30 "vertex_buffer_object"
; jstr jls_cf79ae6addba60ad "8888"
; jstr jls_dbc4d84bfcfe2284 "4444"
; jstr jls_e39db891c3314376 "Complex Texture Processor"


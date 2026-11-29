; jpackage javax.microedition.khronos.opengles
; jinterface GL10 extends GL
; jabstract GL10 glActiveTexture_1
; jabstract GL10 glAlphaFunc_2
; jabstract GL10 glBindTexture_2
; jabstract GL10 glBlendFunc_2
; jabstract GL10 glClear_1
; jabstract GL10 glClearColor_4
; jabstract GL10 glClearDepthf_1
; jabstract GL10 glClearStencil_1
; jabstract GL10 glClientActiveTexture_1
; jabstract GL10 glColor4f_4
; jabstract GL10 glColorMask_4
; jabstract GL10 glColorPointer_4
; jabstract GL10 glCompressedTexImage2D_8
; jabstract GL10 glCompressedTexSubImage2D_9
; jabstract GL10 glCopyTexImage2D_8
; jabstract GL10 glCopyTexSubImage2D_8
; jabstract GL10 glCullFace_1
; jabstract GL10 glDeleteTextures_3
; jabstract GL10 glDeleteTextures_2
; jabstract GL10 glDepthFunc_1
; jabstract GL10 glDepthMask_1
; jabstract GL10 glDepthRangef_2
; jabstract GL10 glDisable_1
; jabstract GL10 glDisableClientState_1
; jabstract GL10 glDrawArrays_3
; jabstract GL10 glDrawElements_4
; jabstract GL10 glEnable_1
; jabstract GL10 glEnableClientState_1
; jabstract GL10 glFinish_0
; jabstract GL10 glFlush_0
; jabstract GL10 glFogf_2
; jabstract GL10 glFogfv_3
; jabstract GL10 glFogfv_2
; jabstract GL10 glFrontFace_1
; jabstract GL10 glFrustumf_6
; jabstract GL10 glGenTextures_3
; jabstract GL10 glGenTextures_2
; jabstract GL10 glGetError_0
; jabstract GL10 glGetIntegerv_3
; jabstract GL10 glGetIntegerv_2
; jabstract GL10 glGetString_1
; jabstract GL10 glHint_2
; jabstract GL10 glLightModelf_2
; jabstract GL10 glLightModelfv_3
; jabstract GL10 glLightModelfv_2
; jabstract GL10 glLightf_3
; jabstract GL10 glLightfv_4
; jabstract GL10 glLightfv_3
; jabstract GL10 glLineWidth_1
; jabstract GL10 glLoadIdentity_0
; jabstract GL10 glLoadMatrixf_2
; jabstract GL10 glLoadMatrixf_1
; jabstract GL10 glLogicOp_1
; jabstract GL10 glMaterialf_3
; jabstract GL10 glMaterialfv_4
; jabstract GL10 glMaterialfv_3
; jabstract GL10 glMatrixMode_1
; jabstract GL10 glMultMatrixf_2
; jabstract GL10 glMultMatrixf_1
; jabstract GL10 glMultiTexCoord4f_5
; jabstract GL10 glNormal3f_3
; jabstract GL10 glNormalPointer_3
; jabstract GL10 glOrthof_6
; jabstract GL10 glPixelStorei_2
; jabstract GL10 glPointSize_1
; jabstract GL10 glPolygonOffset_2
; jabstract GL10 glPopMatrix_0
; jabstract GL10 glPushMatrix_0
; jabstract GL10 glReadPixels_7
; jabstract GL10 glRotatef_4
; jabstract GL10 glRotatex_4
; jabstract GL10 glSampleCoverage_2
; jabstract GL10 glScalef_3
; jabstract GL10 glScalex_3
; jabstract GL10 glScissor_4
; jabstract GL10 glShadeModel_1
; jabstract GL10 glStencilFunc_3
; jabstract GL10 glStencilMask_1
; jabstract GL10 glStencilOp_3
; jabstract GL10 glTexCoordPointer_4
; jabstract GL10 glTexEnvf_3
; jabstract GL10 glTexEnvfv_4
; jabstract GL10 glTexEnvfv_3
; jabstract GL10 glTexImage2D_9
; jabstract GL10 glTexParameterf_3
; jabstract GL10 glTexParameteri_3
; jabstract GL10 glTexSubImage2D_9
; jabstract GL10 glTranslatef_3
; jabstract GL10 glVertexPointer_4
; jabstract GL10 glViewport_4
; jabstract GL10 glBegin_1
; jabstract GL10 glEnd_0
; jabstract GL10 glVertex3f_3
; jabstract GL10 glPolygonMode_2
Global GL10__sinit% = 0
Global GL10__sv_GL_ADD% = 0
Function GL10__sget_GL_ADD%()
    GL10__clinit()
    Return GL10__sv_GL_ADD
    Return 0
End Function
Function GL10__sset_GL_ADD%(v%)
    GL10__clinit()
    GL10__sv_GL_ADD = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_ALIASED_LINE_WIDTH_RANGE% = 0
Function GL10__sget_GL_ALIASED_LINE_WIDTH_RANGE%()
    GL10__clinit()
    Return GL10__sv_GL_ALIASED_LINE_WIDTH_RANGE
    Return 0
End Function
Function GL10__sset_GL_ALIASED_LINE_WIDTH_RANGE%(v%)
    GL10__clinit()
    GL10__sv_GL_ALIASED_LINE_WIDTH_RANGE = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_ALIASED_POINT_SIZE_RANGE% = 0
Function GL10__sget_GL_ALIASED_POINT_SIZE_RANGE%()
    GL10__clinit()
    Return GL10__sv_GL_ALIASED_POINT_SIZE_RANGE
    Return 0
End Function
Function GL10__sset_GL_ALIASED_POINT_SIZE_RANGE%(v%)
    GL10__clinit()
    GL10__sv_GL_ALIASED_POINT_SIZE_RANGE = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_ALPHA% = 0
Function GL10__sget_GL_ALPHA%()
    GL10__clinit()
    Return GL10__sv_GL_ALPHA
    Return 0
End Function
Function GL10__sset_GL_ALPHA%(v%)
    GL10__clinit()
    GL10__sv_GL_ALPHA = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_ALPHA_BITS% = 0
Function GL10__sget_GL_ALPHA_BITS%()
    GL10__clinit()
    Return GL10__sv_GL_ALPHA_BITS
    Return 0
End Function
Function GL10__sset_GL_ALPHA_BITS%(v%)
    GL10__clinit()
    GL10__sv_GL_ALPHA_BITS = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_ALPHA_TEST% = 0
Function GL10__sget_GL_ALPHA_TEST%()
    GL10__clinit()
    Return GL10__sv_GL_ALPHA_TEST
    Return 0
End Function
Function GL10__sset_GL_ALPHA_TEST%(v%)
    GL10__clinit()
    GL10__sv_GL_ALPHA_TEST = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_ALWAYS% = 0
Function GL10__sget_GL_ALWAYS%()
    GL10__clinit()
    Return GL10__sv_GL_ALWAYS
    Return 0
End Function
Function GL10__sset_GL_ALWAYS%(v%)
    GL10__clinit()
    GL10__sv_GL_ALWAYS = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_AMBIENT% = 0
Function GL10__sget_GL_AMBIENT%()
    GL10__clinit()
    Return GL10__sv_GL_AMBIENT
    Return 0
End Function
Function GL10__sset_GL_AMBIENT%(v%)
    GL10__clinit()
    GL10__sv_GL_AMBIENT = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_AMBIENT_AND_DIFFUSE% = 0
Function GL10__sget_GL_AMBIENT_AND_DIFFUSE%()
    GL10__clinit()
    Return GL10__sv_GL_AMBIENT_AND_DIFFUSE
    Return 0
End Function
Function GL10__sset_GL_AMBIENT_AND_DIFFUSE%(v%)
    GL10__clinit()
    GL10__sv_GL_AMBIENT_AND_DIFFUSE = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_AND% = 0
Function GL10__sget_GL_AND%()
    GL10__clinit()
    Return GL10__sv_GL_AND
    Return 0
End Function
Function GL10__sset_GL_AND%(v%)
    GL10__clinit()
    GL10__sv_GL_AND = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_AND_INVERTED% = 0
Function GL10__sget_GL_AND_INVERTED%()
    GL10__clinit()
    Return GL10__sv_GL_AND_INVERTED
    Return 0
End Function
Function GL10__sset_GL_AND_INVERTED%(v%)
    GL10__clinit()
    GL10__sv_GL_AND_INVERTED = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_AND_REVERSE% = 0
Function GL10__sget_GL_AND_REVERSE%()
    GL10__clinit()
    Return GL10__sv_GL_AND_REVERSE
    Return 0
End Function
Function GL10__sset_GL_AND_REVERSE%(v%)
    GL10__clinit()
    GL10__sv_GL_AND_REVERSE = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_BACK% = 0
Function GL10__sget_GL_BACK%()
    GL10__clinit()
    Return GL10__sv_GL_BACK
    Return 0
End Function
Function GL10__sset_GL_BACK%(v%)
    GL10__clinit()
    GL10__sv_GL_BACK = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_BLEND% = 0
Function GL10__sget_GL_BLEND%()
    GL10__clinit()
    Return GL10__sv_GL_BLEND
    Return 0
End Function
Function GL10__sset_GL_BLEND%(v%)
    GL10__clinit()
    GL10__sv_GL_BLEND = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_BLUE_BITS% = 0
Function GL10__sget_GL_BLUE_BITS%()
    GL10__clinit()
    Return GL10__sv_GL_BLUE_BITS
    Return 0
End Function
Function GL10__sset_GL_BLUE_BITS%(v%)
    GL10__clinit()
    GL10__sv_GL_BLUE_BITS = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_BYTE% = 0
Function GL10__sget_GL_BYTE%()
    GL10__clinit()
    Return GL10__sv_GL_BYTE
    Return 0
End Function
Function GL10__sset_GL_BYTE%(v%)
    GL10__clinit()
    GL10__sv_GL_BYTE = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_CCW% = 0
Function GL10__sget_GL_CCW%()
    GL10__clinit()
    Return GL10__sv_GL_CCW
    Return 0
End Function
Function GL10__sset_GL_CCW%(v%)
    GL10__clinit()
    GL10__sv_GL_CCW = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_CLAMP_TO_EDGE% = 0
Function GL10__sget_GL_CLAMP_TO_EDGE%()
    GL10__clinit()
    Return GL10__sv_GL_CLAMP_TO_EDGE
    Return 0
End Function
Function GL10__sset_GL_CLAMP_TO_EDGE%(v%)
    GL10__clinit()
    GL10__sv_GL_CLAMP_TO_EDGE = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_CLEAR% = 0
Function GL10__sget_GL_CLEAR%()
    GL10__clinit()
    Return GL10__sv_GL_CLEAR
    Return 0
End Function
Function GL10__sset_GL_CLEAR%(v%)
    GL10__clinit()
    GL10__sv_GL_CLEAR = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_COLOR_ARRAY% = 0
Function GL10__sget_GL_COLOR_ARRAY%()
    GL10__clinit()
    Return GL10__sv_GL_COLOR_ARRAY
    Return 0
End Function
Function GL10__sset_GL_COLOR_ARRAY%(v%)
    GL10__clinit()
    GL10__sv_GL_COLOR_ARRAY = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_COLOR_BUFFER_BIT% = 0
Function GL10__sget_GL_COLOR_BUFFER_BIT%()
    GL10__clinit()
    Return GL10__sv_GL_COLOR_BUFFER_BIT
    Return 0
End Function
Function GL10__sset_GL_COLOR_BUFFER_BIT%(v%)
    GL10__clinit()
    GL10__sv_GL_COLOR_BUFFER_BIT = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_COLOR_LOGIC_OP% = 0
Function GL10__sget_GL_COLOR_LOGIC_OP%()
    GL10__clinit()
    Return GL10__sv_GL_COLOR_LOGIC_OP
    Return 0
End Function
Function GL10__sset_GL_COLOR_LOGIC_OP%(v%)
    GL10__clinit()
    GL10__sv_GL_COLOR_LOGIC_OP = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_COLOR_MATERIAL% = 0
Function GL10__sget_GL_COLOR_MATERIAL%()
    GL10__clinit()
    Return GL10__sv_GL_COLOR_MATERIAL
    Return 0
End Function
Function GL10__sset_GL_COLOR_MATERIAL%(v%)
    GL10__clinit()
    GL10__sv_GL_COLOR_MATERIAL = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_COMPRESSED_TEXTURE_FORMATS% = 0
Function GL10__sget_GL_COMPRESSED_TEXTURE_FORMATS%()
    GL10__clinit()
    Return GL10__sv_GL_COMPRESSED_TEXTURE_FORMATS
    Return 0
End Function
Function GL10__sset_GL_COMPRESSED_TEXTURE_FORMATS%(v%)
    GL10__clinit()
    GL10__sv_GL_COMPRESSED_TEXTURE_FORMATS = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_CONSTANT_ATTENUATION% = 0
Function GL10__sget_GL_CONSTANT_ATTENUATION%()
    GL10__clinit()
    Return GL10__sv_GL_CONSTANT_ATTENUATION
    Return 0
End Function
Function GL10__sset_GL_CONSTANT_ATTENUATION%(v%)
    GL10__clinit()
    GL10__sv_GL_CONSTANT_ATTENUATION = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_COPY% = 0
Function GL10__sget_GL_COPY%()
    GL10__clinit()
    Return GL10__sv_GL_COPY
    Return 0
End Function
Function GL10__sset_GL_COPY%(v%)
    GL10__clinit()
    GL10__sv_GL_COPY = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_COPY_INVERTED% = 0
Function GL10__sget_GL_COPY_INVERTED%()
    GL10__clinit()
    Return GL10__sv_GL_COPY_INVERTED
    Return 0
End Function
Function GL10__sset_GL_COPY_INVERTED%(v%)
    GL10__clinit()
    GL10__sv_GL_COPY_INVERTED = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_CULL_FACE% = 0
Function GL10__sget_GL_CULL_FACE%()
    GL10__clinit()
    Return GL10__sv_GL_CULL_FACE
    Return 0
End Function
Function GL10__sset_GL_CULL_FACE%(v%)
    GL10__clinit()
    GL10__sv_GL_CULL_FACE = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_CW% = 0
Function GL10__sget_GL_CW%()
    GL10__clinit()
    Return GL10__sv_GL_CW
    Return 0
End Function
Function GL10__sset_GL_CW%(v%)
    GL10__clinit()
    GL10__sv_GL_CW = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_DECAL% = 0
Function GL10__sget_GL_DECAL%()
    GL10__clinit()
    Return GL10__sv_GL_DECAL
    Return 0
End Function
Function GL10__sset_GL_DECAL%(v%)
    GL10__clinit()
    GL10__sv_GL_DECAL = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_DECR% = 0
Function GL10__sget_GL_DECR%()
    GL10__clinit()
    Return GL10__sv_GL_DECR
    Return 0
End Function
Function GL10__sset_GL_DECR%(v%)
    GL10__clinit()
    GL10__sv_GL_DECR = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_DEPTH_BITS% = 0
Function GL10__sget_GL_DEPTH_BITS%()
    GL10__clinit()
    Return GL10__sv_GL_DEPTH_BITS
    Return 0
End Function
Function GL10__sset_GL_DEPTH_BITS%(v%)
    GL10__clinit()
    GL10__sv_GL_DEPTH_BITS = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_DEPTH_BUFFER_BIT% = 0
Function GL10__sget_GL_DEPTH_BUFFER_BIT%()
    GL10__clinit()
    Return GL10__sv_GL_DEPTH_BUFFER_BIT
    Return 0
End Function
Function GL10__sset_GL_DEPTH_BUFFER_BIT%(v%)
    GL10__clinit()
    GL10__sv_GL_DEPTH_BUFFER_BIT = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_DEPTH_TEST% = 0
Function GL10__sget_GL_DEPTH_TEST%()
    GL10__clinit()
    Return GL10__sv_GL_DEPTH_TEST
    Return 0
End Function
Function GL10__sset_GL_DEPTH_TEST%(v%)
    GL10__clinit()
    GL10__sv_GL_DEPTH_TEST = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_DIFFUSE% = 0
Function GL10__sget_GL_DIFFUSE%()
    GL10__clinit()
    Return GL10__sv_GL_DIFFUSE
    Return 0
End Function
Function GL10__sset_GL_DIFFUSE%(v%)
    GL10__clinit()
    GL10__sv_GL_DIFFUSE = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_DITHER% = 0
Function GL10__sget_GL_DITHER%()
    GL10__clinit()
    Return GL10__sv_GL_DITHER
    Return 0
End Function
Function GL10__sset_GL_DITHER%(v%)
    GL10__clinit()
    GL10__sv_GL_DITHER = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_DONT_CARE% = 0
Function GL10__sget_GL_DONT_CARE%()
    GL10__clinit()
    Return GL10__sv_GL_DONT_CARE
    Return 0
End Function
Function GL10__sset_GL_DONT_CARE%(v%)
    GL10__clinit()
    GL10__sv_GL_DONT_CARE = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_DST_ALPHA% = 0
Function GL10__sget_GL_DST_ALPHA%()
    GL10__clinit()
    Return GL10__sv_GL_DST_ALPHA
    Return 0
End Function
Function GL10__sset_GL_DST_ALPHA%(v%)
    GL10__clinit()
    GL10__sv_GL_DST_ALPHA = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_DST_COLOR% = 0
Function GL10__sget_GL_DST_COLOR%()
    GL10__clinit()
    Return GL10__sv_GL_DST_COLOR
    Return 0
End Function
Function GL10__sset_GL_DST_COLOR%(v%)
    GL10__clinit()
    GL10__sv_GL_DST_COLOR = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_EMISSION% = 0
Function GL10__sget_GL_EMISSION%()
    GL10__clinit()
    Return GL10__sv_GL_EMISSION
    Return 0
End Function
Function GL10__sset_GL_EMISSION%(v%)
    GL10__clinit()
    GL10__sv_GL_EMISSION = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_EQUAL% = 0
Function GL10__sget_GL_EQUAL%()
    GL10__clinit()
    Return GL10__sv_GL_EQUAL
    Return 0
End Function
Function GL10__sset_GL_EQUAL%(v%)
    GL10__clinit()
    GL10__sv_GL_EQUAL = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_EQUIV% = 0
Function GL10__sget_GL_EQUIV%()
    GL10__clinit()
    Return GL10__sv_GL_EQUIV
    Return 0
End Function
Function GL10__sset_GL_EQUIV%(v%)
    GL10__clinit()
    GL10__sv_GL_EQUIV = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_EXP% = 0
Function GL10__sget_GL_EXP%()
    GL10__clinit()
    Return GL10__sv_GL_EXP
    Return 0
End Function
Function GL10__sset_GL_EXP%(v%)
    GL10__clinit()
    GL10__sv_GL_EXP = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_EXP2% = 0
Function GL10__sget_GL_EXP2%()
    GL10__clinit()
    Return GL10__sv_GL_EXP2
    Return 0
End Function
Function GL10__sset_GL_EXP2%(v%)
    GL10__clinit()
    GL10__sv_GL_EXP2 = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_EXTENSIONS% = 0
Function GL10__sget_GL_EXTENSIONS%()
    GL10__clinit()
    Return GL10__sv_GL_EXTENSIONS
    Return 0
End Function
Function GL10__sset_GL_EXTENSIONS%(v%)
    GL10__clinit()
    GL10__sv_GL_EXTENSIONS = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_FALSE% = 0
Function GL10__sget_GL_FALSE%()
    GL10__clinit()
    Return GL10__sv_GL_FALSE
    Return 0
End Function
Function GL10__sset_GL_FALSE%(v%)
    GL10__clinit()
    GL10__sv_GL_FALSE = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_FASTEST% = 0
Function GL10__sget_GL_FASTEST%()
    GL10__clinit()
    Return GL10__sv_GL_FASTEST
    Return 0
End Function
Function GL10__sset_GL_FASTEST%(v%)
    GL10__clinit()
    GL10__sv_GL_FASTEST = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_FIXED% = 0
Function GL10__sget_GL_FIXED%()
    GL10__clinit()
    Return GL10__sv_GL_FIXED
    Return 0
End Function
Function GL10__sset_GL_FIXED%(v%)
    GL10__clinit()
    GL10__sv_GL_FIXED = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_FLAT% = 0
Function GL10__sget_GL_FLAT%()
    GL10__clinit()
    Return GL10__sv_GL_FLAT
    Return 0
End Function
Function GL10__sset_GL_FLAT%(v%)
    GL10__clinit()
    GL10__sv_GL_FLAT = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_FLOAT% = 0
Function GL10__sget_GL_FLOAT%()
    GL10__clinit()
    Return GL10__sv_GL_FLOAT
    Return 0
End Function
Function GL10__sset_GL_FLOAT%(v%)
    GL10__clinit()
    GL10__sv_GL_FLOAT = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_FOG% = 0
Function GL10__sget_GL_FOG%()
    GL10__clinit()
    Return GL10__sv_GL_FOG
    Return 0
End Function
Function GL10__sset_GL_FOG%(v%)
    GL10__clinit()
    GL10__sv_GL_FOG = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_FOG_COLOR% = 0
Function GL10__sget_GL_FOG_COLOR%()
    GL10__clinit()
    Return GL10__sv_GL_FOG_COLOR
    Return 0
End Function
Function GL10__sset_GL_FOG_COLOR%(v%)
    GL10__clinit()
    GL10__sv_GL_FOG_COLOR = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_FOG_DENSITY% = 0
Function GL10__sget_GL_FOG_DENSITY%()
    GL10__clinit()
    Return GL10__sv_GL_FOG_DENSITY
    Return 0
End Function
Function GL10__sset_GL_FOG_DENSITY%(v%)
    GL10__clinit()
    GL10__sv_GL_FOG_DENSITY = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_FOG_END% = 0
Function GL10__sget_GL_FOG_END%()
    GL10__clinit()
    Return GL10__sv_GL_FOG_END
    Return 0
End Function
Function GL10__sset_GL_FOG_END%(v%)
    GL10__clinit()
    GL10__sv_GL_FOG_END = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_FOG_HINT% = 0
Function GL10__sget_GL_FOG_HINT%()
    GL10__clinit()
    Return GL10__sv_GL_FOG_HINT
    Return 0
End Function
Function GL10__sset_GL_FOG_HINT%(v%)
    GL10__clinit()
    GL10__sv_GL_FOG_HINT = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_FOG_MODE% = 0
Function GL10__sget_GL_FOG_MODE%()
    GL10__clinit()
    Return GL10__sv_GL_FOG_MODE
    Return 0
End Function
Function GL10__sset_GL_FOG_MODE%(v%)
    GL10__clinit()
    GL10__sv_GL_FOG_MODE = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_FOG_START% = 0
Function GL10__sget_GL_FOG_START%()
    GL10__clinit()
    Return GL10__sv_GL_FOG_START
    Return 0
End Function
Function GL10__sset_GL_FOG_START%(v%)
    GL10__clinit()
    GL10__sv_GL_FOG_START = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_FRONT% = 0
Function GL10__sget_GL_FRONT%()
    GL10__clinit()
    Return GL10__sv_GL_FRONT
    Return 0
End Function
Function GL10__sset_GL_FRONT%(v%)
    GL10__clinit()
    GL10__sv_GL_FRONT = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_FRONT_AND_BACK% = 0
Function GL10__sget_GL_FRONT_AND_BACK%()
    GL10__clinit()
    Return GL10__sv_GL_FRONT_AND_BACK
    Return 0
End Function
Function GL10__sset_GL_FRONT_AND_BACK%(v%)
    GL10__clinit()
    GL10__sv_GL_FRONT_AND_BACK = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_GEQUAL% = 0
Function GL10__sget_GL_GEQUAL%()
    GL10__clinit()
    Return GL10__sv_GL_GEQUAL
    Return 0
End Function
Function GL10__sset_GL_GEQUAL%(v%)
    GL10__clinit()
    GL10__sv_GL_GEQUAL = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_GREATER% = 0
Function GL10__sget_GL_GREATER%()
    GL10__clinit()
    Return GL10__sv_GL_GREATER
    Return 0
End Function
Function GL10__sset_GL_GREATER%(v%)
    GL10__clinit()
    GL10__sv_GL_GREATER = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_GREEN_BITS% = 0
Function GL10__sget_GL_GREEN_BITS%()
    GL10__clinit()
    Return GL10__sv_GL_GREEN_BITS
    Return 0
End Function
Function GL10__sset_GL_GREEN_BITS%(v%)
    GL10__clinit()
    GL10__sv_GL_GREEN_BITS = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_IMPLEMENTATION_COLOR_READ_FORMAT_OES% = 0
Function GL10__sget_GL_IMPLEMENTATION_COLOR_READ_FORMAT_OES%()
    GL10__clinit()
    Return GL10__sv_GL_IMPLEMENTATION_COLOR_READ_FORMAT_OES
    Return 0
End Function
Function GL10__sset_GL_IMPLEMENTATION_COLOR_READ_FORMAT_OES%(v%)
    GL10__clinit()
    GL10__sv_GL_IMPLEMENTATION_COLOR_READ_FORMAT_OES = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_IMPLEMENTATION_COLOR_READ_TYPE_OES% = 0
Function GL10__sget_GL_IMPLEMENTATION_COLOR_READ_TYPE_OES%()
    GL10__clinit()
    Return GL10__sv_GL_IMPLEMENTATION_COLOR_READ_TYPE_OES
    Return 0
End Function
Function GL10__sset_GL_IMPLEMENTATION_COLOR_READ_TYPE_OES%(v%)
    GL10__clinit()
    GL10__sv_GL_IMPLEMENTATION_COLOR_READ_TYPE_OES = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_INCR% = 0
Function GL10__sget_GL_INCR%()
    GL10__clinit()
    Return GL10__sv_GL_INCR
    Return 0
End Function
Function GL10__sset_GL_INCR%(v%)
    GL10__clinit()
    GL10__sv_GL_INCR = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_INVALID_ENUM% = 0
Function GL10__sget_GL_INVALID_ENUM%()
    GL10__clinit()
    Return GL10__sv_GL_INVALID_ENUM
    Return 0
End Function
Function GL10__sset_GL_INVALID_ENUM%(v%)
    GL10__clinit()
    GL10__sv_GL_INVALID_ENUM = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_INVALID_OPERATION% = 0
Function GL10__sget_GL_INVALID_OPERATION%()
    GL10__clinit()
    Return GL10__sv_GL_INVALID_OPERATION
    Return 0
End Function
Function GL10__sset_GL_INVALID_OPERATION%(v%)
    GL10__clinit()
    GL10__sv_GL_INVALID_OPERATION = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_INVALID_VALUE% = 0
Function GL10__sget_GL_INVALID_VALUE%()
    GL10__clinit()
    Return GL10__sv_GL_INVALID_VALUE
    Return 0
End Function
Function GL10__sset_GL_INVALID_VALUE%(v%)
    GL10__clinit()
    GL10__sv_GL_INVALID_VALUE = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_INVERT% = 0
Function GL10__sget_GL_INVERT%()
    GL10__clinit()
    Return GL10__sv_GL_INVERT
    Return 0
End Function
Function GL10__sset_GL_INVERT%(v%)
    GL10__clinit()
    GL10__sv_GL_INVERT = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_KEEP% = 0
Function GL10__sget_GL_KEEP%()
    GL10__clinit()
    Return GL10__sv_GL_KEEP
    Return 0
End Function
Function GL10__sset_GL_KEEP%(v%)
    GL10__clinit()
    GL10__sv_GL_KEEP = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_LEQUAL% = 0
Function GL10__sget_GL_LEQUAL%()
    GL10__clinit()
    Return GL10__sv_GL_LEQUAL
    Return 0
End Function
Function GL10__sset_GL_LEQUAL%(v%)
    GL10__clinit()
    GL10__sv_GL_LEQUAL = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_LESS% = 0
Function GL10__sget_GL_LESS%()
    GL10__clinit()
    Return GL10__sv_GL_LESS
    Return 0
End Function
Function GL10__sset_GL_LESS%(v%)
    GL10__clinit()
    GL10__sv_GL_LESS = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_LIGHT_MODEL_AMBIENT% = 0
Function GL10__sget_GL_LIGHT_MODEL_AMBIENT%()
    GL10__clinit()
    Return GL10__sv_GL_LIGHT_MODEL_AMBIENT
    Return 0
End Function
Function GL10__sset_GL_LIGHT_MODEL_AMBIENT%(v%)
    GL10__clinit()
    GL10__sv_GL_LIGHT_MODEL_AMBIENT = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_LIGHT_MODEL_TWO_SIDE% = 0
Function GL10__sget_GL_LIGHT_MODEL_TWO_SIDE%()
    GL10__clinit()
    Return GL10__sv_GL_LIGHT_MODEL_TWO_SIDE
    Return 0
End Function
Function GL10__sset_GL_LIGHT_MODEL_TWO_SIDE%(v%)
    GL10__clinit()
    GL10__sv_GL_LIGHT_MODEL_TWO_SIDE = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_LIGHT0% = 0
Function GL10__sget_GL_LIGHT0%()
    GL10__clinit()
    Return GL10__sv_GL_LIGHT0
    Return 0
End Function
Function GL10__sset_GL_LIGHT0%(v%)
    GL10__clinit()
    GL10__sv_GL_LIGHT0 = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_LIGHT1% = 0
Function GL10__sget_GL_LIGHT1%()
    GL10__clinit()
    Return GL10__sv_GL_LIGHT1
    Return 0
End Function
Function GL10__sset_GL_LIGHT1%(v%)
    GL10__clinit()
    GL10__sv_GL_LIGHT1 = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_LIGHT2% = 0
Function GL10__sget_GL_LIGHT2%()
    GL10__clinit()
    Return GL10__sv_GL_LIGHT2
    Return 0
End Function
Function GL10__sset_GL_LIGHT2%(v%)
    GL10__clinit()
    GL10__sv_GL_LIGHT2 = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_LIGHT3% = 0
Function GL10__sget_GL_LIGHT3%()
    GL10__clinit()
    Return GL10__sv_GL_LIGHT3
    Return 0
End Function
Function GL10__sset_GL_LIGHT3%(v%)
    GL10__clinit()
    GL10__sv_GL_LIGHT3 = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_LIGHT4% = 0
Function GL10__sget_GL_LIGHT4%()
    GL10__clinit()
    Return GL10__sv_GL_LIGHT4
    Return 0
End Function
Function GL10__sset_GL_LIGHT4%(v%)
    GL10__clinit()
    GL10__sv_GL_LIGHT4 = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_LIGHT5% = 0
Function GL10__sget_GL_LIGHT5%()
    GL10__clinit()
    Return GL10__sv_GL_LIGHT5
    Return 0
End Function
Function GL10__sset_GL_LIGHT5%(v%)
    GL10__clinit()
    GL10__sv_GL_LIGHT5 = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_LIGHT6% = 0
Function GL10__sget_GL_LIGHT6%()
    GL10__clinit()
    Return GL10__sv_GL_LIGHT6
    Return 0
End Function
Function GL10__sset_GL_LIGHT6%(v%)
    GL10__clinit()
    GL10__sv_GL_LIGHT6 = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_LIGHT7% = 0
Function GL10__sget_GL_LIGHT7%()
    GL10__clinit()
    Return GL10__sv_GL_LIGHT7
    Return 0
End Function
Function GL10__sset_GL_LIGHT7%(v%)
    GL10__clinit()
    GL10__sv_GL_LIGHT7 = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_LIGHTING% = 0
Function GL10__sget_GL_LIGHTING%()
    GL10__clinit()
    Return GL10__sv_GL_LIGHTING
    Return 0
End Function
Function GL10__sset_GL_LIGHTING%(v%)
    GL10__clinit()
    GL10__sv_GL_LIGHTING = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_LINE_LOOP% = 0
Function GL10__sget_GL_LINE_LOOP%()
    GL10__clinit()
    Return GL10__sv_GL_LINE_LOOP
    Return 0
End Function
Function GL10__sset_GL_LINE_LOOP%(v%)
    GL10__clinit()
    GL10__sv_GL_LINE_LOOP = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_LINE_SMOOTH% = 0
Function GL10__sget_GL_LINE_SMOOTH%()
    GL10__clinit()
    Return GL10__sv_GL_LINE_SMOOTH
    Return 0
End Function
Function GL10__sset_GL_LINE_SMOOTH%(v%)
    GL10__clinit()
    GL10__sv_GL_LINE_SMOOTH = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_LINE_SMOOTH_HINT% = 0
Function GL10__sget_GL_LINE_SMOOTH_HINT%()
    GL10__clinit()
    Return GL10__sv_GL_LINE_SMOOTH_HINT
    Return 0
End Function
Function GL10__sset_GL_LINE_SMOOTH_HINT%(v%)
    GL10__clinit()
    GL10__sv_GL_LINE_SMOOTH_HINT = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_LINE_STRIP% = 0
Function GL10__sget_GL_LINE_STRIP%()
    GL10__clinit()
    Return GL10__sv_GL_LINE_STRIP
    Return 0
End Function
Function GL10__sset_GL_LINE_STRIP%(v%)
    GL10__clinit()
    GL10__sv_GL_LINE_STRIP = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_LINEAR% = 0
Function GL10__sget_GL_LINEAR%()
    GL10__clinit()
    Return GL10__sv_GL_LINEAR
    Return 0
End Function
Function GL10__sset_GL_LINEAR%(v%)
    GL10__clinit()
    GL10__sv_GL_LINEAR = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_LINEAR_ATTENUATION% = 0
Function GL10__sget_GL_LINEAR_ATTENUATION%()
    GL10__clinit()
    Return GL10__sv_GL_LINEAR_ATTENUATION
    Return 0
End Function
Function GL10__sset_GL_LINEAR_ATTENUATION%(v%)
    GL10__clinit()
    GL10__sv_GL_LINEAR_ATTENUATION = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_LINEAR_MIPMAP_LINEAR% = 0
Function GL10__sget_GL_LINEAR_MIPMAP_LINEAR%()
    GL10__clinit()
    Return GL10__sv_GL_LINEAR_MIPMAP_LINEAR
    Return 0
End Function
Function GL10__sset_GL_LINEAR_MIPMAP_LINEAR%(v%)
    GL10__clinit()
    GL10__sv_GL_LINEAR_MIPMAP_LINEAR = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_LINEAR_MIPMAP_NEAREST% = 0
Function GL10__sget_GL_LINEAR_MIPMAP_NEAREST%()
    GL10__clinit()
    Return GL10__sv_GL_LINEAR_MIPMAP_NEAREST
    Return 0
End Function
Function GL10__sset_GL_LINEAR_MIPMAP_NEAREST%(v%)
    GL10__clinit()
    GL10__sv_GL_LINEAR_MIPMAP_NEAREST = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_LINES% = 0
Function GL10__sget_GL_LINES%()
    GL10__clinit()
    Return GL10__sv_GL_LINES
    Return 0
End Function
Function GL10__sset_GL_LINES%(v%)
    GL10__clinit()
    GL10__sv_GL_LINES = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_LUMINANCE% = 0
Function GL10__sget_GL_LUMINANCE%()
    GL10__clinit()
    Return GL10__sv_GL_LUMINANCE
    Return 0
End Function
Function GL10__sset_GL_LUMINANCE%(v%)
    GL10__clinit()
    GL10__sv_GL_LUMINANCE = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_LUMINANCE_ALPHA% = 0
Function GL10__sget_GL_LUMINANCE_ALPHA%()
    GL10__clinit()
    Return GL10__sv_GL_LUMINANCE_ALPHA
    Return 0
End Function
Function GL10__sset_GL_LUMINANCE_ALPHA%(v%)
    GL10__clinit()
    GL10__sv_GL_LUMINANCE_ALPHA = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_MAX_ELEMENTS_INDICES% = 0
Function GL10__sget_GL_MAX_ELEMENTS_INDICES%()
    GL10__clinit()
    Return GL10__sv_GL_MAX_ELEMENTS_INDICES
    Return 0
End Function
Function GL10__sset_GL_MAX_ELEMENTS_INDICES%(v%)
    GL10__clinit()
    GL10__sv_GL_MAX_ELEMENTS_INDICES = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_MAX_ELEMENTS_VERTICES% = 0
Function GL10__sget_GL_MAX_ELEMENTS_VERTICES%()
    GL10__clinit()
    Return GL10__sv_GL_MAX_ELEMENTS_VERTICES
    Return 0
End Function
Function GL10__sset_GL_MAX_ELEMENTS_VERTICES%(v%)
    GL10__clinit()
    GL10__sv_GL_MAX_ELEMENTS_VERTICES = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_MAX_LIGHTS% = 0
Function GL10__sget_GL_MAX_LIGHTS%()
    GL10__clinit()
    Return GL10__sv_GL_MAX_LIGHTS
    Return 0
End Function
Function GL10__sset_GL_MAX_LIGHTS%(v%)
    GL10__clinit()
    GL10__sv_GL_MAX_LIGHTS = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_MAX_MODELVIEW_STACK_DEPTH% = 0
Function GL10__sget_GL_MAX_MODELVIEW_STACK_DEPTH%()
    GL10__clinit()
    Return GL10__sv_GL_MAX_MODELVIEW_STACK_DEPTH
    Return 0
End Function
Function GL10__sset_GL_MAX_MODELVIEW_STACK_DEPTH%(v%)
    GL10__clinit()
    GL10__sv_GL_MAX_MODELVIEW_STACK_DEPTH = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_MAX_PROJECTION_STACK_DEPTH% = 0
Function GL10__sget_GL_MAX_PROJECTION_STACK_DEPTH%()
    GL10__clinit()
    Return GL10__sv_GL_MAX_PROJECTION_STACK_DEPTH
    Return 0
End Function
Function GL10__sset_GL_MAX_PROJECTION_STACK_DEPTH%(v%)
    GL10__clinit()
    GL10__sv_GL_MAX_PROJECTION_STACK_DEPTH = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_MAX_TEXTURE_SIZE% = 0
Function GL10__sget_GL_MAX_TEXTURE_SIZE%()
    GL10__clinit()
    Return GL10__sv_GL_MAX_TEXTURE_SIZE
    Return 0
End Function
Function GL10__sset_GL_MAX_TEXTURE_SIZE%(v%)
    GL10__clinit()
    GL10__sv_GL_MAX_TEXTURE_SIZE = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_MAX_TEXTURE_STACK_DEPTH% = 0
Function GL10__sget_GL_MAX_TEXTURE_STACK_DEPTH%()
    GL10__clinit()
    Return GL10__sv_GL_MAX_TEXTURE_STACK_DEPTH
    Return 0
End Function
Function GL10__sset_GL_MAX_TEXTURE_STACK_DEPTH%(v%)
    GL10__clinit()
    GL10__sv_GL_MAX_TEXTURE_STACK_DEPTH = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_MAX_TEXTURE_UNITS% = 0
Function GL10__sget_GL_MAX_TEXTURE_UNITS%()
    GL10__clinit()
    Return GL10__sv_GL_MAX_TEXTURE_UNITS
    Return 0
End Function
Function GL10__sset_GL_MAX_TEXTURE_UNITS%(v%)
    GL10__clinit()
    GL10__sv_GL_MAX_TEXTURE_UNITS = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_MAX_VIEWPORT_DIMS% = 0
Function GL10__sget_GL_MAX_VIEWPORT_DIMS%()
    GL10__clinit()
    Return GL10__sv_GL_MAX_VIEWPORT_DIMS
    Return 0
End Function
Function GL10__sset_GL_MAX_VIEWPORT_DIMS%(v%)
    GL10__clinit()
    GL10__sv_GL_MAX_VIEWPORT_DIMS = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_MODELVIEW% = 0
Function GL10__sget_GL_MODELVIEW%()
    GL10__clinit()
    Return GL10__sv_GL_MODELVIEW
    Return 0
End Function
Function GL10__sset_GL_MODELVIEW%(v%)
    GL10__clinit()
    GL10__sv_GL_MODELVIEW = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_MODULATE% = 0
Function GL10__sget_GL_MODULATE%()
    GL10__clinit()
    Return GL10__sv_GL_MODULATE
    Return 0
End Function
Function GL10__sset_GL_MODULATE%(v%)
    GL10__clinit()
    GL10__sv_GL_MODULATE = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_MULTISAMPLE% = 0
Function GL10__sget_GL_MULTISAMPLE%()
    GL10__clinit()
    Return GL10__sv_GL_MULTISAMPLE
    Return 0
End Function
Function GL10__sset_GL_MULTISAMPLE%(v%)
    GL10__clinit()
    GL10__sv_GL_MULTISAMPLE = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_NAND% = 0
Function GL10__sget_GL_NAND%()
    GL10__clinit()
    Return GL10__sv_GL_NAND
    Return 0
End Function
Function GL10__sset_GL_NAND%(v%)
    GL10__clinit()
    GL10__sv_GL_NAND = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_NEAREST% = 0
Function GL10__sget_GL_NEAREST%()
    GL10__clinit()
    Return GL10__sv_GL_NEAREST
    Return 0
End Function
Function GL10__sset_GL_NEAREST%(v%)
    GL10__clinit()
    GL10__sv_GL_NEAREST = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_NEAREST_MIPMAP_LINEAR% = 0
Function GL10__sget_GL_NEAREST_MIPMAP_LINEAR%()
    GL10__clinit()
    Return GL10__sv_GL_NEAREST_MIPMAP_LINEAR
    Return 0
End Function
Function GL10__sset_GL_NEAREST_MIPMAP_LINEAR%(v%)
    GL10__clinit()
    GL10__sv_GL_NEAREST_MIPMAP_LINEAR = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_NEAREST_MIPMAP_NEAREST% = 0
Function GL10__sget_GL_NEAREST_MIPMAP_NEAREST%()
    GL10__clinit()
    Return GL10__sv_GL_NEAREST_MIPMAP_NEAREST
    Return 0
End Function
Function GL10__sset_GL_NEAREST_MIPMAP_NEAREST%(v%)
    GL10__clinit()
    GL10__sv_GL_NEAREST_MIPMAP_NEAREST = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_NEVER% = 0
Function GL10__sget_GL_NEVER%()
    GL10__clinit()
    Return GL10__sv_GL_NEVER
    Return 0
End Function
Function GL10__sset_GL_NEVER%(v%)
    GL10__clinit()
    GL10__sv_GL_NEVER = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_NICEST% = 0
Function GL10__sget_GL_NICEST%()
    GL10__clinit()
    Return GL10__sv_GL_NICEST
    Return 0
End Function
Function GL10__sset_GL_NICEST%(v%)
    GL10__clinit()
    GL10__sv_GL_NICEST = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_NO_ERROR% = 0
Function GL10__sget_GL_NO_ERROR%()
    GL10__clinit()
    Return GL10__sv_GL_NO_ERROR
    Return 0
End Function
Function GL10__sset_GL_NO_ERROR%(v%)
    GL10__clinit()
    GL10__sv_GL_NO_ERROR = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_NOOP% = 0
Function GL10__sget_GL_NOOP%()
    GL10__clinit()
    Return GL10__sv_GL_NOOP
    Return 0
End Function
Function GL10__sset_GL_NOOP%(v%)
    GL10__clinit()
    GL10__sv_GL_NOOP = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_NOR% = 0
Function GL10__sget_GL_NOR%()
    GL10__clinit()
    Return GL10__sv_GL_NOR
    Return 0
End Function
Function GL10__sset_GL_NOR%(v%)
    GL10__clinit()
    GL10__sv_GL_NOR = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_NORMAL_ARRAY% = 0
Function GL10__sget_GL_NORMAL_ARRAY%()
    GL10__clinit()
    Return GL10__sv_GL_NORMAL_ARRAY
    Return 0
End Function
Function GL10__sset_GL_NORMAL_ARRAY%(v%)
    GL10__clinit()
    GL10__sv_GL_NORMAL_ARRAY = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_NORMALIZE% = 0
Function GL10__sget_GL_NORMALIZE%()
    GL10__clinit()
    Return GL10__sv_GL_NORMALIZE
    Return 0
End Function
Function GL10__sset_GL_NORMALIZE%(v%)
    GL10__clinit()
    GL10__sv_GL_NORMALIZE = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_NOTEQUAL% = 0
Function GL10__sget_GL_NOTEQUAL%()
    GL10__clinit()
    Return GL10__sv_GL_NOTEQUAL
    Return 0
End Function
Function GL10__sset_GL_NOTEQUAL%(v%)
    GL10__clinit()
    GL10__sv_GL_NOTEQUAL = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_NUM_COMPRESSED_TEXTURE_FORMATS% = 0
Function GL10__sget_GL_NUM_COMPRESSED_TEXTURE_FORMATS%()
    GL10__clinit()
    Return GL10__sv_GL_NUM_COMPRESSED_TEXTURE_FORMATS
    Return 0
End Function
Function GL10__sset_GL_NUM_COMPRESSED_TEXTURE_FORMATS%(v%)
    GL10__clinit()
    GL10__sv_GL_NUM_COMPRESSED_TEXTURE_FORMATS = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_ONE% = 0
Function GL10__sget_GL_ONE%()
    GL10__clinit()
    Return GL10__sv_GL_ONE
    Return 0
End Function
Function GL10__sset_GL_ONE%(v%)
    GL10__clinit()
    GL10__sv_GL_ONE = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_ONE_MINUS_DST_ALPHA% = 0
Function GL10__sget_GL_ONE_MINUS_DST_ALPHA%()
    GL10__clinit()
    Return GL10__sv_GL_ONE_MINUS_DST_ALPHA
    Return 0
End Function
Function GL10__sset_GL_ONE_MINUS_DST_ALPHA%(v%)
    GL10__clinit()
    GL10__sv_GL_ONE_MINUS_DST_ALPHA = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_ONE_MINUS_DST_COLOR% = 0
Function GL10__sget_GL_ONE_MINUS_DST_COLOR%()
    GL10__clinit()
    Return GL10__sv_GL_ONE_MINUS_DST_COLOR
    Return 0
End Function
Function GL10__sset_GL_ONE_MINUS_DST_COLOR%(v%)
    GL10__clinit()
    GL10__sv_GL_ONE_MINUS_DST_COLOR = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_ONE_MINUS_SRC_ALPHA% = 0
Function GL10__sget_GL_ONE_MINUS_SRC_ALPHA%()
    GL10__clinit()
    Return GL10__sv_GL_ONE_MINUS_SRC_ALPHA
    Return 0
End Function
Function GL10__sset_GL_ONE_MINUS_SRC_ALPHA%(v%)
    GL10__clinit()
    GL10__sv_GL_ONE_MINUS_SRC_ALPHA = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_ONE_MINUS_SRC_COLOR% = 0
Function GL10__sget_GL_ONE_MINUS_SRC_COLOR%()
    GL10__clinit()
    Return GL10__sv_GL_ONE_MINUS_SRC_COLOR
    Return 0
End Function
Function GL10__sset_GL_ONE_MINUS_SRC_COLOR%(v%)
    GL10__clinit()
    GL10__sv_GL_ONE_MINUS_SRC_COLOR = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_OR% = 0
Function GL10__sget_GL_OR%()
    GL10__clinit()
    Return GL10__sv_GL_OR
    Return 0
End Function
Function GL10__sset_GL_OR%(v%)
    GL10__clinit()
    GL10__sv_GL_OR = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_OR_INVERTED% = 0
Function GL10__sget_GL_OR_INVERTED%()
    GL10__clinit()
    Return GL10__sv_GL_OR_INVERTED
    Return 0
End Function
Function GL10__sset_GL_OR_INVERTED%(v%)
    GL10__clinit()
    GL10__sv_GL_OR_INVERTED = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_OR_REVERSE% = 0
Function GL10__sget_GL_OR_REVERSE%()
    GL10__clinit()
    Return GL10__sv_GL_OR_REVERSE
    Return 0
End Function
Function GL10__sset_GL_OR_REVERSE%(v%)
    GL10__clinit()
    GL10__sv_GL_OR_REVERSE = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_OUT_OF_MEMORY% = 0
Function GL10__sget_GL_OUT_OF_MEMORY%()
    GL10__clinit()
    Return GL10__sv_GL_OUT_OF_MEMORY
    Return 0
End Function
Function GL10__sset_GL_OUT_OF_MEMORY%(v%)
    GL10__clinit()
    GL10__sv_GL_OUT_OF_MEMORY = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_PACK_ALIGNMENT% = 0
Function GL10__sget_GL_PACK_ALIGNMENT%()
    GL10__clinit()
    Return GL10__sv_GL_PACK_ALIGNMENT
    Return 0
End Function
Function GL10__sset_GL_PACK_ALIGNMENT%(v%)
    GL10__clinit()
    GL10__sv_GL_PACK_ALIGNMENT = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_PALETTE4_R5_G6_B5_OES% = 0
Function GL10__sget_GL_PALETTE4_R5_G6_B5_OES%()
    GL10__clinit()
    Return GL10__sv_GL_PALETTE4_R5_G6_B5_OES
    Return 0
End Function
Function GL10__sset_GL_PALETTE4_R5_G6_B5_OES%(v%)
    GL10__clinit()
    GL10__sv_GL_PALETTE4_R5_G6_B5_OES = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_PALETTE4_RGB5_A1_OES% = 0
Function GL10__sget_GL_PALETTE4_RGB5_A1_OES%()
    GL10__clinit()
    Return GL10__sv_GL_PALETTE4_RGB5_A1_OES
    Return 0
End Function
Function GL10__sset_GL_PALETTE4_RGB5_A1_OES%(v%)
    GL10__clinit()
    GL10__sv_GL_PALETTE4_RGB5_A1_OES = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_PALETTE4_RGB8_OES% = 0
Function GL10__sget_GL_PALETTE4_RGB8_OES%()
    GL10__clinit()
    Return GL10__sv_GL_PALETTE4_RGB8_OES
    Return 0
End Function
Function GL10__sset_GL_PALETTE4_RGB8_OES%(v%)
    GL10__clinit()
    GL10__sv_GL_PALETTE4_RGB8_OES = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_PALETTE4_RGBA4_OES% = 0
Function GL10__sget_GL_PALETTE4_RGBA4_OES%()
    GL10__clinit()
    Return GL10__sv_GL_PALETTE4_RGBA4_OES
    Return 0
End Function
Function GL10__sset_GL_PALETTE4_RGBA4_OES%(v%)
    GL10__clinit()
    GL10__sv_GL_PALETTE4_RGBA4_OES = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_PALETTE4_RGBA8_OES% = 0
Function GL10__sget_GL_PALETTE4_RGBA8_OES%()
    GL10__clinit()
    Return GL10__sv_GL_PALETTE4_RGBA8_OES
    Return 0
End Function
Function GL10__sset_GL_PALETTE4_RGBA8_OES%(v%)
    GL10__clinit()
    GL10__sv_GL_PALETTE4_RGBA8_OES = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_PALETTE8_R5_G6_B5_OES% = 0
Function GL10__sget_GL_PALETTE8_R5_G6_B5_OES%()
    GL10__clinit()
    Return GL10__sv_GL_PALETTE8_R5_G6_B5_OES
    Return 0
End Function
Function GL10__sset_GL_PALETTE8_R5_G6_B5_OES%(v%)
    GL10__clinit()
    GL10__sv_GL_PALETTE8_R5_G6_B5_OES = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_PALETTE8_RGB5_A1_OES% = 0
Function GL10__sget_GL_PALETTE8_RGB5_A1_OES%()
    GL10__clinit()
    Return GL10__sv_GL_PALETTE8_RGB5_A1_OES
    Return 0
End Function
Function GL10__sset_GL_PALETTE8_RGB5_A1_OES%(v%)
    GL10__clinit()
    GL10__sv_GL_PALETTE8_RGB5_A1_OES = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_PALETTE8_RGB8_OES% = 0
Function GL10__sget_GL_PALETTE8_RGB8_OES%()
    GL10__clinit()
    Return GL10__sv_GL_PALETTE8_RGB8_OES
    Return 0
End Function
Function GL10__sset_GL_PALETTE8_RGB8_OES%(v%)
    GL10__clinit()
    GL10__sv_GL_PALETTE8_RGB8_OES = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_PALETTE8_RGBA4_OES% = 0
Function GL10__sget_GL_PALETTE8_RGBA4_OES%()
    GL10__clinit()
    Return GL10__sv_GL_PALETTE8_RGBA4_OES
    Return 0
End Function
Function GL10__sset_GL_PALETTE8_RGBA4_OES%(v%)
    GL10__clinit()
    GL10__sv_GL_PALETTE8_RGBA4_OES = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_PALETTE8_RGBA8_OES% = 0
Function GL10__sget_GL_PALETTE8_RGBA8_OES%()
    GL10__clinit()
    Return GL10__sv_GL_PALETTE8_RGBA8_OES
    Return 0
End Function
Function GL10__sset_GL_PALETTE8_RGBA8_OES%(v%)
    GL10__clinit()
    GL10__sv_GL_PALETTE8_RGBA8_OES = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_PERSPECTIVE_CORRECTION_HINT% = 0
Function GL10__sget_GL_PERSPECTIVE_CORRECTION_HINT%()
    GL10__clinit()
    Return GL10__sv_GL_PERSPECTIVE_CORRECTION_HINT
    Return 0
End Function
Function GL10__sset_GL_PERSPECTIVE_CORRECTION_HINT%(v%)
    GL10__clinit()
    GL10__sv_GL_PERSPECTIVE_CORRECTION_HINT = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_POINT_SMOOTH% = 0
Function GL10__sget_GL_POINT_SMOOTH%()
    GL10__clinit()
    Return GL10__sv_GL_POINT_SMOOTH
    Return 0
End Function
Function GL10__sset_GL_POINT_SMOOTH%(v%)
    GL10__clinit()
    GL10__sv_GL_POINT_SMOOTH = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_POINT_SMOOTH_HINT% = 0
Function GL10__sget_GL_POINT_SMOOTH_HINT%()
    GL10__clinit()
    Return GL10__sv_GL_POINT_SMOOTH_HINT
    Return 0
End Function
Function GL10__sset_GL_POINT_SMOOTH_HINT%(v%)
    GL10__clinit()
    GL10__sv_GL_POINT_SMOOTH_HINT = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_POINTS% = 0
Function GL10__sget_GL_POINTS%()
    GL10__clinit()
    Return GL10__sv_GL_POINTS
    Return 0
End Function
Function GL10__sset_GL_POINTS%(v%)
    GL10__clinit()
    GL10__sv_GL_POINTS = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_POINT_FADE_THRESHOLD_SIZE% = 0
Function GL10__sget_GL_POINT_FADE_THRESHOLD_SIZE%()
    GL10__clinit()
    Return GL10__sv_GL_POINT_FADE_THRESHOLD_SIZE
    Return 0
End Function
Function GL10__sset_GL_POINT_FADE_THRESHOLD_SIZE%(v%)
    GL10__clinit()
    GL10__sv_GL_POINT_FADE_THRESHOLD_SIZE = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_POINT_SIZE% = 0
Function GL10__sget_GL_POINT_SIZE%()
    GL10__clinit()
    Return GL10__sv_GL_POINT_SIZE
    Return 0
End Function
Function GL10__sset_GL_POINT_SIZE%(v%)
    GL10__clinit()
    GL10__sv_GL_POINT_SIZE = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_POLYGON_OFFSET_FILL% = 0
Function GL10__sget_GL_POLYGON_OFFSET_FILL%()
    GL10__clinit()
    Return GL10__sv_GL_POLYGON_OFFSET_FILL
    Return 0
End Function
Function GL10__sset_GL_POLYGON_OFFSET_FILL%(v%)
    GL10__clinit()
    GL10__sv_GL_POLYGON_OFFSET_FILL = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_POLYGON_SMOOTH_HINT% = 0
Function GL10__sget_GL_POLYGON_SMOOTH_HINT%()
    GL10__clinit()
    Return GL10__sv_GL_POLYGON_SMOOTH_HINT
    Return 0
End Function
Function GL10__sset_GL_POLYGON_SMOOTH_HINT%(v%)
    GL10__clinit()
    GL10__sv_GL_POLYGON_SMOOTH_HINT = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_POSITION% = 0
Function GL10__sget_GL_POSITION%()
    GL10__clinit()
    Return GL10__sv_GL_POSITION
    Return 0
End Function
Function GL10__sset_GL_POSITION%(v%)
    GL10__clinit()
    GL10__sv_GL_POSITION = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_PROJECTION% = 0
Function GL10__sget_GL_PROJECTION%()
    GL10__clinit()
    Return GL10__sv_GL_PROJECTION
    Return 0
End Function
Function GL10__sset_GL_PROJECTION%(v%)
    GL10__clinit()
    GL10__sv_GL_PROJECTION = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_QUADRATIC_ATTENUATION% = 0
Function GL10__sget_GL_QUADRATIC_ATTENUATION%()
    GL10__clinit()
    Return GL10__sv_GL_QUADRATIC_ATTENUATION
    Return 0
End Function
Function GL10__sset_GL_QUADRATIC_ATTENUATION%(v%)
    GL10__clinit()
    GL10__sv_GL_QUADRATIC_ATTENUATION = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_RED_BITS% = 0
Function GL10__sget_GL_RED_BITS%()
    GL10__clinit()
    Return GL10__sv_GL_RED_BITS
    Return 0
End Function
Function GL10__sset_GL_RED_BITS%(v%)
    GL10__clinit()
    GL10__sv_GL_RED_BITS = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_RENDERER% = 0
Function GL10__sget_GL_RENDERER%()
    GL10__clinit()
    Return GL10__sv_GL_RENDERER
    Return 0
End Function
Function GL10__sset_GL_RENDERER%(v%)
    GL10__clinit()
    GL10__sv_GL_RENDERER = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_REPEAT% = 0
Function GL10__sget_GL_REPEAT%()
    GL10__clinit()
    Return GL10__sv_GL_REPEAT
    Return 0
End Function
Function GL10__sset_GL_REPEAT%(v%)
    GL10__clinit()
    GL10__sv_GL_REPEAT = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_REPLACE% = 0
Function GL10__sget_GL_REPLACE%()
    GL10__clinit()
    Return GL10__sv_GL_REPLACE
    Return 0
End Function
Function GL10__sset_GL_REPLACE%(v%)
    GL10__clinit()
    GL10__sv_GL_REPLACE = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_RESCALE_NORMAL% = 0
Function GL10__sget_GL_RESCALE_NORMAL%()
    GL10__clinit()
    Return GL10__sv_GL_RESCALE_NORMAL
    Return 0
End Function
Function GL10__sset_GL_RESCALE_NORMAL%(v%)
    GL10__clinit()
    GL10__sv_GL_RESCALE_NORMAL = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_RGB% = 0
Function GL10__sget_GL_RGB%()
    GL10__clinit()
    Return GL10__sv_GL_RGB
    Return 0
End Function
Function GL10__sset_GL_RGB%(v%)
    GL10__clinit()
    GL10__sv_GL_RGB = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_RGBA% = 0
Function GL10__sget_GL_RGBA%()
    GL10__clinit()
    Return GL10__sv_GL_RGBA
    Return 0
End Function
Function GL10__sset_GL_RGBA%(v%)
    GL10__clinit()
    GL10__sv_GL_RGBA = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_SAMPLE_ALPHA_TO_COVERAGE% = 0
Function GL10__sget_GL_SAMPLE_ALPHA_TO_COVERAGE%()
    GL10__clinit()
    Return GL10__sv_GL_SAMPLE_ALPHA_TO_COVERAGE
    Return 0
End Function
Function GL10__sset_GL_SAMPLE_ALPHA_TO_COVERAGE%(v%)
    GL10__clinit()
    GL10__sv_GL_SAMPLE_ALPHA_TO_COVERAGE = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_SAMPLE_ALPHA_TO_ONE% = 0
Function GL10__sget_GL_SAMPLE_ALPHA_TO_ONE%()
    GL10__clinit()
    Return GL10__sv_GL_SAMPLE_ALPHA_TO_ONE
    Return 0
End Function
Function GL10__sset_GL_SAMPLE_ALPHA_TO_ONE%(v%)
    GL10__clinit()
    GL10__sv_GL_SAMPLE_ALPHA_TO_ONE = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_SAMPLE_COVERAGE% = 0
Function GL10__sget_GL_SAMPLE_COVERAGE%()
    GL10__clinit()
    Return GL10__sv_GL_SAMPLE_COVERAGE
    Return 0
End Function
Function GL10__sset_GL_SAMPLE_COVERAGE%(v%)
    GL10__clinit()
    GL10__sv_GL_SAMPLE_COVERAGE = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_SCISSOR_TEST% = 0
Function GL10__sget_GL_SCISSOR_TEST%()
    GL10__clinit()
    Return GL10__sv_GL_SCISSOR_TEST
    Return 0
End Function
Function GL10__sset_GL_SCISSOR_TEST%(v%)
    GL10__clinit()
    GL10__sv_GL_SCISSOR_TEST = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_SET% = 0
Function GL10__sget_GL_SET%()
    GL10__clinit()
    Return GL10__sv_GL_SET
    Return 0
End Function
Function GL10__sset_GL_SET%(v%)
    GL10__clinit()
    GL10__sv_GL_SET = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_SHININESS% = 0
Function GL10__sget_GL_SHININESS%()
    GL10__clinit()
    Return GL10__sv_GL_SHININESS
    Return 0
End Function
Function GL10__sset_GL_SHININESS%(v%)
    GL10__clinit()
    GL10__sv_GL_SHININESS = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_SHORT% = 0
Function GL10__sget_GL_SHORT%()
    GL10__clinit()
    Return GL10__sv_GL_SHORT
    Return 0
End Function
Function GL10__sset_GL_SHORT%(v%)
    GL10__clinit()
    GL10__sv_GL_SHORT = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_SMOOTH% = 0
Function GL10__sget_GL_SMOOTH%()
    GL10__clinit()
    Return GL10__sv_GL_SMOOTH
    Return 0
End Function
Function GL10__sset_GL_SMOOTH%(v%)
    GL10__clinit()
    GL10__sv_GL_SMOOTH = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_SMOOTH_LINE_WIDTH_RANGE% = 0
Function GL10__sget_GL_SMOOTH_LINE_WIDTH_RANGE%()
    GL10__clinit()
    Return GL10__sv_GL_SMOOTH_LINE_WIDTH_RANGE
    Return 0
End Function
Function GL10__sset_GL_SMOOTH_LINE_WIDTH_RANGE%(v%)
    GL10__clinit()
    GL10__sv_GL_SMOOTH_LINE_WIDTH_RANGE = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_SMOOTH_POINT_SIZE_RANGE% = 0
Function GL10__sget_GL_SMOOTH_POINT_SIZE_RANGE%()
    GL10__clinit()
    Return GL10__sv_GL_SMOOTH_POINT_SIZE_RANGE
    Return 0
End Function
Function GL10__sset_GL_SMOOTH_POINT_SIZE_RANGE%(v%)
    GL10__clinit()
    GL10__sv_GL_SMOOTH_POINT_SIZE_RANGE = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_SPECULAR% = 0
Function GL10__sget_GL_SPECULAR%()
    GL10__clinit()
    Return GL10__sv_GL_SPECULAR
    Return 0
End Function
Function GL10__sset_GL_SPECULAR%(v%)
    GL10__clinit()
    GL10__sv_GL_SPECULAR = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_SPOT_CUTOFF% = 0
Function GL10__sget_GL_SPOT_CUTOFF%()
    GL10__clinit()
    Return GL10__sv_GL_SPOT_CUTOFF
    Return 0
End Function
Function GL10__sset_GL_SPOT_CUTOFF%(v%)
    GL10__clinit()
    GL10__sv_GL_SPOT_CUTOFF = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_SPOT_DIRECTION% = 0
Function GL10__sget_GL_SPOT_DIRECTION%()
    GL10__clinit()
    Return GL10__sv_GL_SPOT_DIRECTION
    Return 0
End Function
Function GL10__sset_GL_SPOT_DIRECTION%(v%)
    GL10__clinit()
    GL10__sv_GL_SPOT_DIRECTION = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_SPOT_EXPONENT% = 0
Function GL10__sget_GL_SPOT_EXPONENT%()
    GL10__clinit()
    Return GL10__sv_GL_SPOT_EXPONENT
    Return 0
End Function
Function GL10__sset_GL_SPOT_EXPONENT%(v%)
    GL10__clinit()
    GL10__sv_GL_SPOT_EXPONENT = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_SRC_ALPHA% = 0
Function GL10__sget_GL_SRC_ALPHA%()
    GL10__clinit()
    Return GL10__sv_GL_SRC_ALPHA
    Return 0
End Function
Function GL10__sset_GL_SRC_ALPHA%(v%)
    GL10__clinit()
    GL10__sv_GL_SRC_ALPHA = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_SRC_ALPHA_SATURATE% = 0
Function GL10__sget_GL_SRC_ALPHA_SATURATE%()
    GL10__clinit()
    Return GL10__sv_GL_SRC_ALPHA_SATURATE
    Return 0
End Function
Function GL10__sset_GL_SRC_ALPHA_SATURATE%(v%)
    GL10__clinit()
    GL10__sv_GL_SRC_ALPHA_SATURATE = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_SRC_COLOR% = 0
Function GL10__sget_GL_SRC_COLOR%()
    GL10__clinit()
    Return GL10__sv_GL_SRC_COLOR
    Return 0
End Function
Function GL10__sset_GL_SRC_COLOR%(v%)
    GL10__clinit()
    GL10__sv_GL_SRC_COLOR = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_STACK_OVERFLOW% = 0
Function GL10__sget_GL_STACK_OVERFLOW%()
    GL10__clinit()
    Return GL10__sv_GL_STACK_OVERFLOW
    Return 0
End Function
Function GL10__sset_GL_STACK_OVERFLOW%(v%)
    GL10__clinit()
    GL10__sv_GL_STACK_OVERFLOW = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_STACK_UNDERFLOW% = 0
Function GL10__sget_GL_STACK_UNDERFLOW%()
    GL10__clinit()
    Return GL10__sv_GL_STACK_UNDERFLOW
    Return 0
End Function
Function GL10__sset_GL_STACK_UNDERFLOW%(v%)
    GL10__clinit()
    GL10__sv_GL_STACK_UNDERFLOW = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_STENCIL_BITS% = 0
Function GL10__sget_GL_STENCIL_BITS%()
    GL10__clinit()
    Return GL10__sv_GL_STENCIL_BITS
    Return 0
End Function
Function GL10__sset_GL_STENCIL_BITS%(v%)
    GL10__clinit()
    GL10__sv_GL_STENCIL_BITS = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_STENCIL_BUFFER_BIT% = 0
Function GL10__sget_GL_STENCIL_BUFFER_BIT%()
    GL10__clinit()
    Return GL10__sv_GL_STENCIL_BUFFER_BIT
    Return 0
End Function
Function GL10__sset_GL_STENCIL_BUFFER_BIT%(v%)
    GL10__clinit()
    GL10__sv_GL_STENCIL_BUFFER_BIT = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_STENCIL_TEST% = 0
Function GL10__sget_GL_STENCIL_TEST%()
    GL10__clinit()
    Return GL10__sv_GL_STENCIL_TEST
    Return 0
End Function
Function GL10__sset_GL_STENCIL_TEST%(v%)
    GL10__clinit()
    GL10__sv_GL_STENCIL_TEST = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_SUBPIXEL_BITS% = 0
Function GL10__sget_GL_SUBPIXEL_BITS%()
    GL10__clinit()
    Return GL10__sv_GL_SUBPIXEL_BITS
    Return 0
End Function
Function GL10__sset_GL_SUBPIXEL_BITS%(v%)
    GL10__clinit()
    GL10__sv_GL_SUBPIXEL_BITS = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_TEXTURE% = 0
Function GL10__sget_GL_TEXTURE%()
    GL10__clinit()
    Return GL10__sv_GL_TEXTURE
    Return 0
End Function
Function GL10__sset_GL_TEXTURE%(v%)
    GL10__clinit()
    GL10__sv_GL_TEXTURE = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_TEXTURE_2D% = 0
Function GL10__sget_GL_TEXTURE_2D%()
    GL10__clinit()
    Return GL10__sv_GL_TEXTURE_2D
    Return 0
End Function
Function GL10__sset_GL_TEXTURE_2D%(v%)
    GL10__clinit()
    GL10__sv_GL_TEXTURE_2D = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_TEXTURE_COORD_ARRAY% = 0
Function GL10__sget_GL_TEXTURE_COORD_ARRAY%()
    GL10__clinit()
    Return GL10__sv_GL_TEXTURE_COORD_ARRAY
    Return 0
End Function
Function GL10__sset_GL_TEXTURE_COORD_ARRAY%(v%)
    GL10__clinit()
    GL10__sv_GL_TEXTURE_COORD_ARRAY = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_TEXTURE_ENV% = 0
Function GL10__sget_GL_TEXTURE_ENV%()
    GL10__clinit()
    Return GL10__sv_GL_TEXTURE_ENV
    Return 0
End Function
Function GL10__sset_GL_TEXTURE_ENV%(v%)
    GL10__clinit()
    GL10__sv_GL_TEXTURE_ENV = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_TEXTURE_ENV_COLOR% = 0
Function GL10__sget_GL_TEXTURE_ENV_COLOR%()
    GL10__clinit()
    Return GL10__sv_GL_TEXTURE_ENV_COLOR
    Return 0
End Function
Function GL10__sset_GL_TEXTURE_ENV_COLOR%(v%)
    GL10__clinit()
    GL10__sv_GL_TEXTURE_ENV_COLOR = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_TEXTURE_ENV_MODE% = 0
Function GL10__sget_GL_TEXTURE_ENV_MODE%()
    GL10__clinit()
    Return GL10__sv_GL_TEXTURE_ENV_MODE
    Return 0
End Function
Function GL10__sset_GL_TEXTURE_ENV_MODE%(v%)
    GL10__clinit()
    GL10__sv_GL_TEXTURE_ENV_MODE = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_TEXTURE_MAG_FILTER% = 0
Function GL10__sget_GL_TEXTURE_MAG_FILTER%()
    GL10__clinit()
    Return GL10__sv_GL_TEXTURE_MAG_FILTER
    Return 0
End Function
Function GL10__sset_GL_TEXTURE_MAG_FILTER%(v%)
    GL10__clinit()
    GL10__sv_GL_TEXTURE_MAG_FILTER = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_TEXTURE_MIN_FILTER% = 0
Function GL10__sget_GL_TEXTURE_MIN_FILTER%()
    GL10__clinit()
    Return GL10__sv_GL_TEXTURE_MIN_FILTER
    Return 0
End Function
Function GL10__sset_GL_TEXTURE_MIN_FILTER%(v%)
    GL10__clinit()
    GL10__sv_GL_TEXTURE_MIN_FILTER = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_TEXTURE_WRAP_S% = 0
Function GL10__sget_GL_TEXTURE_WRAP_S%()
    GL10__clinit()
    Return GL10__sv_GL_TEXTURE_WRAP_S
    Return 0
End Function
Function GL10__sset_GL_TEXTURE_WRAP_S%(v%)
    GL10__clinit()
    GL10__sv_GL_TEXTURE_WRAP_S = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_TEXTURE_WRAP_T% = 0
Function GL10__sget_GL_TEXTURE_WRAP_T%()
    GL10__clinit()
    Return GL10__sv_GL_TEXTURE_WRAP_T
    Return 0
End Function
Function GL10__sset_GL_TEXTURE_WRAP_T%(v%)
    GL10__clinit()
    GL10__sv_GL_TEXTURE_WRAP_T = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_TEXTURE0% = 0
Function GL10__sget_GL_TEXTURE0%()
    GL10__clinit()
    Return GL10__sv_GL_TEXTURE0
    Return 0
End Function
Function GL10__sset_GL_TEXTURE0%(v%)
    GL10__clinit()
    GL10__sv_GL_TEXTURE0 = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_TEXTURE1% = 0
Function GL10__sget_GL_TEXTURE1%()
    GL10__clinit()
    Return GL10__sv_GL_TEXTURE1
    Return 0
End Function
Function GL10__sset_GL_TEXTURE1%(v%)
    GL10__clinit()
    GL10__sv_GL_TEXTURE1 = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_TEXTURE2% = 0
Function GL10__sget_GL_TEXTURE2%()
    GL10__clinit()
    Return GL10__sv_GL_TEXTURE2
    Return 0
End Function
Function GL10__sset_GL_TEXTURE2%(v%)
    GL10__clinit()
    GL10__sv_GL_TEXTURE2 = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_TEXTURE3% = 0
Function GL10__sget_GL_TEXTURE3%()
    GL10__clinit()
    Return GL10__sv_GL_TEXTURE3
    Return 0
End Function
Function GL10__sset_GL_TEXTURE3%(v%)
    GL10__clinit()
    GL10__sv_GL_TEXTURE3 = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_TEXTURE4% = 0
Function GL10__sget_GL_TEXTURE4%()
    GL10__clinit()
    Return GL10__sv_GL_TEXTURE4
    Return 0
End Function
Function GL10__sset_GL_TEXTURE4%(v%)
    GL10__clinit()
    GL10__sv_GL_TEXTURE4 = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_TEXTURE5% = 0
Function GL10__sget_GL_TEXTURE5%()
    GL10__clinit()
    Return GL10__sv_GL_TEXTURE5
    Return 0
End Function
Function GL10__sset_GL_TEXTURE5%(v%)
    GL10__clinit()
    GL10__sv_GL_TEXTURE5 = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_TEXTURE6% = 0
Function GL10__sget_GL_TEXTURE6%()
    GL10__clinit()
    Return GL10__sv_GL_TEXTURE6
    Return 0
End Function
Function GL10__sset_GL_TEXTURE6%(v%)
    GL10__clinit()
    GL10__sv_GL_TEXTURE6 = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_TEXTURE7% = 0
Function GL10__sget_GL_TEXTURE7%()
    GL10__clinit()
    Return GL10__sv_GL_TEXTURE7
    Return 0
End Function
Function GL10__sset_GL_TEXTURE7%(v%)
    GL10__clinit()
    GL10__sv_GL_TEXTURE7 = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_TEXTURE8% = 0
Function GL10__sget_GL_TEXTURE8%()
    GL10__clinit()
    Return GL10__sv_GL_TEXTURE8
    Return 0
End Function
Function GL10__sset_GL_TEXTURE8%(v%)
    GL10__clinit()
    GL10__sv_GL_TEXTURE8 = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_TEXTURE9% = 0
Function GL10__sget_GL_TEXTURE9%()
    GL10__clinit()
    Return GL10__sv_GL_TEXTURE9
    Return 0
End Function
Function GL10__sset_GL_TEXTURE9%(v%)
    GL10__clinit()
    GL10__sv_GL_TEXTURE9 = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_TEXTURE10% = 0
Function GL10__sget_GL_TEXTURE10%()
    GL10__clinit()
    Return GL10__sv_GL_TEXTURE10
    Return 0
End Function
Function GL10__sset_GL_TEXTURE10%(v%)
    GL10__clinit()
    GL10__sv_GL_TEXTURE10 = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_TEXTURE11% = 0
Function GL10__sget_GL_TEXTURE11%()
    GL10__clinit()
    Return GL10__sv_GL_TEXTURE11
    Return 0
End Function
Function GL10__sset_GL_TEXTURE11%(v%)
    GL10__clinit()
    GL10__sv_GL_TEXTURE11 = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_TEXTURE12% = 0
Function GL10__sget_GL_TEXTURE12%()
    GL10__clinit()
    Return GL10__sv_GL_TEXTURE12
    Return 0
End Function
Function GL10__sset_GL_TEXTURE12%(v%)
    GL10__clinit()
    GL10__sv_GL_TEXTURE12 = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_TEXTURE13% = 0
Function GL10__sget_GL_TEXTURE13%()
    GL10__clinit()
    Return GL10__sv_GL_TEXTURE13
    Return 0
End Function
Function GL10__sset_GL_TEXTURE13%(v%)
    GL10__clinit()
    GL10__sv_GL_TEXTURE13 = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_TEXTURE14% = 0
Function GL10__sget_GL_TEXTURE14%()
    GL10__clinit()
    Return GL10__sv_GL_TEXTURE14
    Return 0
End Function
Function GL10__sset_GL_TEXTURE14%(v%)
    GL10__clinit()
    GL10__sv_GL_TEXTURE14 = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_TEXTURE15% = 0
Function GL10__sget_GL_TEXTURE15%()
    GL10__clinit()
    Return GL10__sv_GL_TEXTURE15
    Return 0
End Function
Function GL10__sset_GL_TEXTURE15%(v%)
    GL10__clinit()
    GL10__sv_GL_TEXTURE15 = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_TEXTURE16% = 0
Function GL10__sget_GL_TEXTURE16%()
    GL10__clinit()
    Return GL10__sv_GL_TEXTURE16
    Return 0
End Function
Function GL10__sset_GL_TEXTURE16%(v%)
    GL10__clinit()
    GL10__sv_GL_TEXTURE16 = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_TEXTURE17% = 0
Function GL10__sget_GL_TEXTURE17%()
    GL10__clinit()
    Return GL10__sv_GL_TEXTURE17
    Return 0
End Function
Function GL10__sset_GL_TEXTURE17%(v%)
    GL10__clinit()
    GL10__sv_GL_TEXTURE17 = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_TEXTURE18% = 0
Function GL10__sget_GL_TEXTURE18%()
    GL10__clinit()
    Return GL10__sv_GL_TEXTURE18
    Return 0
End Function
Function GL10__sset_GL_TEXTURE18%(v%)
    GL10__clinit()
    GL10__sv_GL_TEXTURE18 = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_TEXTURE19% = 0
Function GL10__sget_GL_TEXTURE19%()
    GL10__clinit()
    Return GL10__sv_GL_TEXTURE19
    Return 0
End Function
Function GL10__sset_GL_TEXTURE19%(v%)
    GL10__clinit()
    GL10__sv_GL_TEXTURE19 = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_TEXTURE20% = 0
Function GL10__sget_GL_TEXTURE20%()
    GL10__clinit()
    Return GL10__sv_GL_TEXTURE20
    Return 0
End Function
Function GL10__sset_GL_TEXTURE20%(v%)
    GL10__clinit()
    GL10__sv_GL_TEXTURE20 = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_TEXTURE21% = 0
Function GL10__sget_GL_TEXTURE21%()
    GL10__clinit()
    Return GL10__sv_GL_TEXTURE21
    Return 0
End Function
Function GL10__sset_GL_TEXTURE21%(v%)
    GL10__clinit()
    GL10__sv_GL_TEXTURE21 = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_TEXTURE22% = 0
Function GL10__sget_GL_TEXTURE22%()
    GL10__clinit()
    Return GL10__sv_GL_TEXTURE22
    Return 0
End Function
Function GL10__sset_GL_TEXTURE22%(v%)
    GL10__clinit()
    GL10__sv_GL_TEXTURE22 = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_TEXTURE23% = 0
Function GL10__sget_GL_TEXTURE23%()
    GL10__clinit()
    Return GL10__sv_GL_TEXTURE23
    Return 0
End Function
Function GL10__sset_GL_TEXTURE23%(v%)
    GL10__clinit()
    GL10__sv_GL_TEXTURE23 = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_TEXTURE24% = 0
Function GL10__sget_GL_TEXTURE24%()
    GL10__clinit()
    Return GL10__sv_GL_TEXTURE24
    Return 0
End Function
Function GL10__sset_GL_TEXTURE24%(v%)
    GL10__clinit()
    GL10__sv_GL_TEXTURE24 = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_TEXTURE25% = 0
Function GL10__sget_GL_TEXTURE25%()
    GL10__clinit()
    Return GL10__sv_GL_TEXTURE25
    Return 0
End Function
Function GL10__sset_GL_TEXTURE25%(v%)
    GL10__clinit()
    GL10__sv_GL_TEXTURE25 = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_TEXTURE26% = 0
Function GL10__sget_GL_TEXTURE26%()
    GL10__clinit()
    Return GL10__sv_GL_TEXTURE26
    Return 0
End Function
Function GL10__sset_GL_TEXTURE26%(v%)
    GL10__clinit()
    GL10__sv_GL_TEXTURE26 = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_TEXTURE27% = 0
Function GL10__sget_GL_TEXTURE27%()
    GL10__clinit()
    Return GL10__sv_GL_TEXTURE27
    Return 0
End Function
Function GL10__sset_GL_TEXTURE27%(v%)
    GL10__clinit()
    GL10__sv_GL_TEXTURE27 = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_TEXTURE28% = 0
Function GL10__sget_GL_TEXTURE28%()
    GL10__clinit()
    Return GL10__sv_GL_TEXTURE28
    Return 0
End Function
Function GL10__sset_GL_TEXTURE28%(v%)
    GL10__clinit()
    GL10__sv_GL_TEXTURE28 = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_TEXTURE29% = 0
Function GL10__sget_GL_TEXTURE29%()
    GL10__clinit()
    Return GL10__sv_GL_TEXTURE29
    Return 0
End Function
Function GL10__sset_GL_TEXTURE29%(v%)
    GL10__clinit()
    GL10__sv_GL_TEXTURE29 = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_TEXTURE30% = 0
Function GL10__sget_GL_TEXTURE30%()
    GL10__clinit()
    Return GL10__sv_GL_TEXTURE30
    Return 0
End Function
Function GL10__sset_GL_TEXTURE30%(v%)
    GL10__clinit()
    GL10__sv_GL_TEXTURE30 = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_TEXTURE31% = 0
Function GL10__sget_GL_TEXTURE31%()
    GL10__clinit()
    Return GL10__sv_GL_TEXTURE31
    Return 0
End Function
Function GL10__sset_GL_TEXTURE31%(v%)
    GL10__clinit()
    GL10__sv_GL_TEXTURE31 = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_TRIANGLE_FAN% = 0
Function GL10__sget_GL_TRIANGLE_FAN%()
    GL10__clinit()
    Return GL10__sv_GL_TRIANGLE_FAN
    Return 0
End Function
Function GL10__sset_GL_TRIANGLE_FAN%(v%)
    GL10__clinit()
    GL10__sv_GL_TRIANGLE_FAN = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_TRIANGLE_STRIP% = 0
Function GL10__sget_GL_TRIANGLE_STRIP%()
    GL10__clinit()
    Return GL10__sv_GL_TRIANGLE_STRIP
    Return 0
End Function
Function GL10__sset_GL_TRIANGLE_STRIP%(v%)
    GL10__clinit()
    GL10__sv_GL_TRIANGLE_STRIP = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_TRIANGLES% = 0
Function GL10__sget_GL_TRIANGLES%()
    GL10__clinit()
    Return GL10__sv_GL_TRIANGLES
    Return 0
End Function
Function GL10__sset_GL_TRIANGLES%(v%)
    GL10__clinit()
    GL10__sv_GL_TRIANGLES = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_TRUE% = 0
Function GL10__sget_GL_TRUE%()
    GL10__clinit()
    Return GL10__sv_GL_TRUE
    Return 0
End Function
Function GL10__sset_GL_TRUE%(v%)
    GL10__clinit()
    GL10__sv_GL_TRUE = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_UNPACK_ALIGNMENT% = 0
Function GL10__sget_GL_UNPACK_ALIGNMENT%()
    GL10__clinit()
    Return GL10__sv_GL_UNPACK_ALIGNMENT
    Return 0
End Function
Function GL10__sset_GL_UNPACK_ALIGNMENT%(v%)
    GL10__clinit()
    GL10__sv_GL_UNPACK_ALIGNMENT = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_UNSIGNED_BYTE% = 0
Function GL10__sget_GL_UNSIGNED_BYTE%()
    GL10__clinit()
    Return GL10__sv_GL_UNSIGNED_BYTE
    Return 0
End Function
Function GL10__sset_GL_UNSIGNED_BYTE%(v%)
    GL10__clinit()
    GL10__sv_GL_UNSIGNED_BYTE = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_UNSIGNED_SHORT% = 0
Function GL10__sget_GL_UNSIGNED_SHORT%()
    GL10__clinit()
    Return GL10__sv_GL_UNSIGNED_SHORT
    Return 0
End Function
Function GL10__sset_GL_UNSIGNED_SHORT%(v%)
    GL10__clinit()
    GL10__sv_GL_UNSIGNED_SHORT = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_UNSIGNED_SHORT_4_4_4_4% = 0
Function GL10__sget_GL_UNSIGNED_SHORT_4_4_4_4%()
    GL10__clinit()
    Return GL10__sv_GL_UNSIGNED_SHORT_4_4_4_4
    Return 0
End Function
Function GL10__sset_GL_UNSIGNED_SHORT_4_4_4_4%(v%)
    GL10__clinit()
    GL10__sv_GL_UNSIGNED_SHORT_4_4_4_4 = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_UNSIGNED_SHORT_5_5_5_1% = 0
Function GL10__sget_GL_UNSIGNED_SHORT_5_5_5_1%()
    GL10__clinit()
    Return GL10__sv_GL_UNSIGNED_SHORT_5_5_5_1
    Return 0
End Function
Function GL10__sset_GL_UNSIGNED_SHORT_5_5_5_1%(v%)
    GL10__clinit()
    GL10__sv_GL_UNSIGNED_SHORT_5_5_5_1 = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_UNSIGNED_SHORT_5_6_5% = 0
Function GL10__sget_GL_UNSIGNED_SHORT_5_6_5%()
    GL10__clinit()
    Return GL10__sv_GL_UNSIGNED_SHORT_5_6_5
    Return 0
End Function
Function GL10__sset_GL_UNSIGNED_SHORT_5_6_5%(v%)
    GL10__clinit()
    GL10__sv_GL_UNSIGNED_SHORT_5_6_5 = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_VENDOR% = 0
Function GL10__sget_GL_VENDOR%()
    GL10__clinit()
    Return GL10__sv_GL_VENDOR
    Return 0
End Function
Function GL10__sset_GL_VENDOR%(v%)
    GL10__clinit()
    GL10__sv_GL_VENDOR = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_VERSION% = 0
Function GL10__sget_GL_VERSION%()
    GL10__clinit()
    Return GL10__sv_GL_VERSION
    Return 0
End Function
Function GL10__sset_GL_VERSION%(v%)
    GL10__clinit()
    GL10__sv_GL_VERSION = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_VERTEX_ARRAY% = 0
Function GL10__sget_GL_VERTEX_ARRAY%()
    GL10__clinit()
    Return GL10__sv_GL_VERTEX_ARRAY
    Return 0
End Function
Function GL10__sset_GL_VERTEX_ARRAY%(v%)
    GL10__clinit()
    GL10__sv_GL_VERTEX_ARRAY = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_XOR% = 0
Function GL10__sget_GL_XOR%()
    GL10__clinit()
    Return GL10__sv_GL_XOR
    Return 0
End Function
Function GL10__sset_GL_XOR%(v%)
    GL10__clinit()
    GL10__sv_GL_XOR = v
    Return v
    Return 0
End Function
Global GL10__sv_GL_ZERO% = 0
Function GL10__sget_GL_ZERO%()
    GL10__clinit()
    Return GL10__sv_GL_ZERO
    Return 0
End Function
Function GL10__sset_GL_ZERO%(v%)
    GL10__clinit()
    GL10__sv_GL_ZERO = v
    Return v
    Return 0
End Function
Function GL10__clinit%()
    If (GL10__sinit <> 0) Then
        Return 0
    EndIf
    GL10__sinit = 1
    GL10__sv_GL_ADD = 260
    GL10__sv_GL_ALIASED_LINE_WIDTH_RANGE = 33902
    GL10__sv_GL_ALIASED_POINT_SIZE_RANGE = 33901
    GL10__sv_GL_ALPHA = 6406
    GL10__sv_GL_ALPHA_BITS = 3413
    GL10__sv_GL_ALPHA_TEST = 3008
    GL10__sv_GL_ALWAYS = 519
    GL10__sv_GL_AMBIENT = 4608
    GL10__sv_GL_AMBIENT_AND_DIFFUSE = 5634
    GL10__sv_GL_AND = 5377
    GL10__sv_GL_AND_INVERTED = 5380
    GL10__sv_GL_AND_REVERSE = 5378
    GL10__sv_GL_BACK = 1029
    GL10__sv_GL_BLEND = 3042
    GL10__sv_GL_BLUE_BITS = 3412
    GL10__sv_GL_BYTE = 5120
    GL10__sv_GL_CCW = 2305
    GL10__sv_GL_CLAMP_TO_EDGE = 33071
    GL10__sv_GL_CLEAR = 5376
    GL10__sv_GL_COLOR_ARRAY = 32886
    GL10__sv_GL_COLOR_BUFFER_BIT = 16384
    GL10__sv_GL_COLOR_LOGIC_OP = 3058
    GL10__sv_GL_COLOR_MATERIAL = 2903
    GL10__sv_GL_COMPRESSED_TEXTURE_FORMATS = 34467
    GL10__sv_GL_CONSTANT_ATTENUATION = 4615
    GL10__sv_GL_COPY = 5379
    GL10__sv_GL_COPY_INVERTED = 5388
    GL10__sv_GL_CULL_FACE = 2884
    GL10__sv_GL_CW = 2304
    GL10__sv_GL_DECAL = 8449
    GL10__sv_GL_DECR = 7683
    GL10__sv_GL_DEPTH_BITS = 3414
    GL10__sv_GL_DEPTH_BUFFER_BIT = 256
    GL10__sv_GL_DEPTH_TEST = 2929
    GL10__sv_GL_DIFFUSE = 4609
    GL10__sv_GL_DITHER = 3024
    GL10__sv_GL_DONT_CARE = 4352
    GL10__sv_GL_DST_ALPHA = 772
    GL10__sv_GL_DST_COLOR = 774
    GL10__sv_GL_EMISSION = 5632
    GL10__sv_GL_EQUAL = 514
    GL10__sv_GL_EQUIV = 5385
    GL10__sv_GL_EXP = 2048
    GL10__sv_GL_EXP2 = 2049
    GL10__sv_GL_EXTENSIONS = 7939
    GL10__sv_GL_FALSE = 0
    GL10__sv_GL_FASTEST = 4353
    GL10__sv_GL_FIXED = 5132
    GL10__sv_GL_FLAT = 7424
    GL10__sv_GL_FLOAT = 5126
    GL10__sv_GL_FOG = 2912
    GL10__sv_GL_FOG_COLOR = 2918
    GL10__sv_GL_FOG_DENSITY = 2914
    GL10__sv_GL_FOG_END = 2916
    GL10__sv_GL_FOG_HINT = 3156
    GL10__sv_GL_FOG_MODE = 2917
    GL10__sv_GL_FOG_START = 2915
    GL10__sv_GL_FRONT = 1028
    GL10__sv_GL_FRONT_AND_BACK = 1032
    GL10__sv_GL_GEQUAL = 518
    GL10__sv_GL_GREATER = 516
    GL10__sv_GL_GREEN_BITS = 3411
    GL10__sv_GL_IMPLEMENTATION_COLOR_READ_FORMAT_OES = 35739
    GL10__sv_GL_IMPLEMENTATION_COLOR_READ_TYPE_OES = 35738
    GL10__sv_GL_INCR = 7682
    GL10__sv_GL_INVALID_ENUM = 1280
    GL10__sv_GL_INVALID_OPERATION = 1282
    GL10__sv_GL_INVALID_VALUE = 1281
    GL10__sv_GL_INVERT = 5386
    GL10__sv_GL_KEEP = 7680
    GL10__sv_GL_LEQUAL = 515
    GL10__sv_GL_LESS = 513
    GL10__sv_GL_LIGHT_MODEL_AMBIENT = 2899
    GL10__sv_GL_LIGHT_MODEL_TWO_SIDE = 2898
    GL10__sv_GL_LIGHT0 = 16384
    GL10__sv_GL_LIGHT1 = 16385
    GL10__sv_GL_LIGHT2 = 16386
    GL10__sv_GL_LIGHT3 = 16387
    GL10__sv_GL_LIGHT4 = 16388
    GL10__sv_GL_LIGHT5 = 16389
    GL10__sv_GL_LIGHT6 = 16390
    GL10__sv_GL_LIGHT7 = 16391
    GL10__sv_GL_LIGHTING = 2896
    GL10__sv_GL_LINE_LOOP = 2
    GL10__sv_GL_LINE_SMOOTH = 2848
    GL10__sv_GL_LINE_SMOOTH_HINT = 3154
    GL10__sv_GL_LINE_STRIP = 3
    GL10__sv_GL_LINEAR = 9729
    GL10__sv_GL_LINEAR_ATTENUATION = 4616
    GL10__sv_GL_LINEAR_MIPMAP_LINEAR = 9987
    GL10__sv_GL_LINEAR_MIPMAP_NEAREST = 9985
    GL10__sv_GL_LINES = 1
    GL10__sv_GL_LUMINANCE = 6409
    GL10__sv_GL_LUMINANCE_ALPHA = 6410
    GL10__sv_GL_MAX_ELEMENTS_INDICES = 33001
    GL10__sv_GL_MAX_ELEMENTS_VERTICES = 33000
    GL10__sv_GL_MAX_LIGHTS = 3377
    GL10__sv_GL_MAX_MODELVIEW_STACK_DEPTH = 3382
    GL10__sv_GL_MAX_PROJECTION_STACK_DEPTH = 3384
    GL10__sv_GL_MAX_TEXTURE_SIZE = 3379
    GL10__sv_GL_MAX_TEXTURE_STACK_DEPTH = 3385
    GL10__sv_GL_MAX_TEXTURE_UNITS = 34018
    GL10__sv_GL_MAX_VIEWPORT_DIMS = 3386
    GL10__sv_GL_MODELVIEW = 5888
    GL10__sv_GL_MODULATE = 8448
    GL10__sv_GL_MULTISAMPLE = 32925
    GL10__sv_GL_NAND = 5390
    GL10__sv_GL_NEAREST = 9728
    GL10__sv_GL_NEAREST_MIPMAP_LINEAR = 9986
    GL10__sv_GL_NEAREST_MIPMAP_NEAREST = 9984
    GL10__sv_GL_NEVER = 512
    GL10__sv_GL_NICEST = 4354
    GL10__sv_GL_NO_ERROR = 0
    GL10__sv_GL_NOOP = 5381
    GL10__sv_GL_NOR = 5384
    GL10__sv_GL_NORMAL_ARRAY = 32885
    GL10__sv_GL_NORMALIZE = 2977
    GL10__sv_GL_NOTEQUAL = 517
    GL10__sv_GL_NUM_COMPRESSED_TEXTURE_FORMATS = 34466
    GL10__sv_GL_ONE = 1
    GL10__sv_GL_ONE_MINUS_DST_ALPHA = 773
    GL10__sv_GL_ONE_MINUS_DST_COLOR = 775
    GL10__sv_GL_ONE_MINUS_SRC_ALPHA = 771
    GL10__sv_GL_ONE_MINUS_SRC_COLOR = 769
    GL10__sv_GL_OR = 5383
    GL10__sv_GL_OR_INVERTED = 5389
    GL10__sv_GL_OR_REVERSE = 5387
    GL10__sv_GL_OUT_OF_MEMORY = 1285
    GL10__sv_GL_PACK_ALIGNMENT = 3333
    GL10__sv_GL_PALETTE4_R5_G6_B5_OES = 35730
    GL10__sv_GL_PALETTE4_RGB5_A1_OES = 35732
    GL10__sv_GL_PALETTE4_RGB8_OES = 35728
    GL10__sv_GL_PALETTE4_RGBA4_OES = 35731
    GL10__sv_GL_PALETTE4_RGBA8_OES = 35729
    GL10__sv_GL_PALETTE8_R5_G6_B5_OES = 35735
    GL10__sv_GL_PALETTE8_RGB5_A1_OES = 35737
    GL10__sv_GL_PALETTE8_RGB8_OES = 35733
    GL10__sv_GL_PALETTE8_RGBA4_OES = 35736
    GL10__sv_GL_PALETTE8_RGBA8_OES = 35734
    GL10__sv_GL_PERSPECTIVE_CORRECTION_HINT = 3152
    GL10__sv_GL_POINT_SMOOTH = 2832
    GL10__sv_GL_POINT_SMOOTH_HINT = 3153
    GL10__sv_GL_POINTS = 0
    GL10__sv_GL_POINT_FADE_THRESHOLD_SIZE = 33064
    GL10__sv_GL_POINT_SIZE = 2833
    GL10__sv_GL_POLYGON_OFFSET_FILL = 32823
    GL10__sv_GL_POLYGON_SMOOTH_HINT = 3155
    GL10__sv_GL_POSITION = 4611
    GL10__sv_GL_PROJECTION = 5889
    GL10__sv_GL_QUADRATIC_ATTENUATION = 4617
    GL10__sv_GL_RED_BITS = 3410
    GL10__sv_GL_RENDERER = 7937
    GL10__sv_GL_REPEAT = 10497
    GL10__sv_GL_REPLACE = 7681
    GL10__sv_GL_RESCALE_NORMAL = 32826
    GL10__sv_GL_RGB = 6407
    GL10__sv_GL_RGBA = 6408
    GL10__sv_GL_SAMPLE_ALPHA_TO_COVERAGE = 32926
    GL10__sv_GL_SAMPLE_ALPHA_TO_ONE = 32927
    GL10__sv_GL_SAMPLE_COVERAGE = 32928
    GL10__sv_GL_SCISSOR_TEST = 3089
    GL10__sv_GL_SET = 5391
    GL10__sv_GL_SHININESS = 5633
    GL10__sv_GL_SHORT = 5122
    GL10__sv_GL_SMOOTH = 7425
    GL10__sv_GL_SMOOTH_LINE_WIDTH_RANGE = 2850
    GL10__sv_GL_SMOOTH_POINT_SIZE_RANGE = 2834
    GL10__sv_GL_SPECULAR = 4610
    GL10__sv_GL_SPOT_CUTOFF = 4614
    GL10__sv_GL_SPOT_DIRECTION = 4612
    GL10__sv_GL_SPOT_EXPONENT = 4613
    GL10__sv_GL_SRC_ALPHA = 770
    GL10__sv_GL_SRC_ALPHA_SATURATE = 776
    GL10__sv_GL_SRC_COLOR = 768
    GL10__sv_GL_STACK_OVERFLOW = 1283
    GL10__sv_GL_STACK_UNDERFLOW = 1284
    GL10__sv_GL_STENCIL_BITS = 3415
    GL10__sv_GL_STENCIL_BUFFER_BIT = 1024
    GL10__sv_GL_STENCIL_TEST = 2960
    GL10__sv_GL_SUBPIXEL_BITS = 3408
    GL10__sv_GL_TEXTURE = 5890
    GL10__sv_GL_TEXTURE_2D = 3553
    GL10__sv_GL_TEXTURE_COORD_ARRAY = 32888
    GL10__sv_GL_TEXTURE_ENV = 8960
    GL10__sv_GL_TEXTURE_ENV_COLOR = 8705
    GL10__sv_GL_TEXTURE_ENV_MODE = 8704
    GL10__sv_GL_TEXTURE_MAG_FILTER = 10240
    GL10__sv_GL_TEXTURE_MIN_FILTER = 10241
    GL10__sv_GL_TEXTURE_WRAP_S = 10242
    GL10__sv_GL_TEXTURE_WRAP_T = 10243
    GL10__sv_GL_TEXTURE0 = 33984
    GL10__sv_GL_TEXTURE1 = 33985
    GL10__sv_GL_TEXTURE2 = 33986
    GL10__sv_GL_TEXTURE3 = 33987
    GL10__sv_GL_TEXTURE4 = 33988
    GL10__sv_GL_TEXTURE5 = 33989
    GL10__sv_GL_TEXTURE6 = 33990
    GL10__sv_GL_TEXTURE7 = 33991
    GL10__sv_GL_TEXTURE8 = 33992
    GL10__sv_GL_TEXTURE9 = 33993
    GL10__sv_GL_TEXTURE10 = 33994
    GL10__sv_GL_TEXTURE11 = 33995
    GL10__sv_GL_TEXTURE12 = 33996
    GL10__sv_GL_TEXTURE13 = 33997
    GL10__sv_GL_TEXTURE14 = 33998
    GL10__sv_GL_TEXTURE15 = 33999
    GL10__sv_GL_TEXTURE16 = 34000
    GL10__sv_GL_TEXTURE17 = 34001
    GL10__sv_GL_TEXTURE18 = 34002
    GL10__sv_GL_TEXTURE19 = 34003
    GL10__sv_GL_TEXTURE20 = 34004
    GL10__sv_GL_TEXTURE21 = 34005
    GL10__sv_GL_TEXTURE22 = 34006
    GL10__sv_GL_TEXTURE23 = 34007
    GL10__sv_GL_TEXTURE24 = 34008
    GL10__sv_GL_TEXTURE25 = 34009
    GL10__sv_GL_TEXTURE26 = 34010
    GL10__sv_GL_TEXTURE27 = 34011
    GL10__sv_GL_TEXTURE28 = 34012
    GL10__sv_GL_TEXTURE29 = 34013
    GL10__sv_GL_TEXTURE30 = 34014
    GL10__sv_GL_TEXTURE31 = 34015
    GL10__sv_GL_TRIANGLE_FAN = 6
    GL10__sv_GL_TRIANGLE_STRIP = 5
    GL10__sv_GL_TRIANGLES = 4
    GL10__sv_GL_TRUE = 1
    GL10__sv_GL_UNPACK_ALIGNMENT = 3317
    GL10__sv_GL_UNSIGNED_BYTE = 5121
    GL10__sv_GL_UNSIGNED_SHORT = 5123
    GL10__sv_GL_UNSIGNED_SHORT_4_4_4_4 = 32819
    GL10__sv_GL_UNSIGNED_SHORT_5_5_5_1 = 32820
    GL10__sv_GL_UNSIGNED_SHORT_5_6_5 = 33635
    GL10__sv_GL_VENDOR = 7936
    GL10__sv_GL_VERSION = 7938
    GL10__sv_GL_VERTEX_ARRAY = 32884
    GL10__sv_GL_XOR = 5382
    GL10__sv_GL_ZERO = 0
    Return 0
    Return 0
End Function


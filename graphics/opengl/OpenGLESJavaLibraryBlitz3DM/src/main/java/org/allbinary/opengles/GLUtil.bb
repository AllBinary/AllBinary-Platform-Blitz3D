; jpackage org.allbinary.opengles
; jclass GLUtil extends Object
; jfield GLUtil BYTES_PER_FLOAT NULL_FLOAT_BUFFER
Global GLUtil__sinit% = 0
Global GLUtil__sv_instance% = 0
Function GLUtil__sget_instance%()
    GLUtil__clinit()
    Return GLUtil__sv_instance
    Return 0
End Function
Function GLUtil__sset_instance%(v%)
    GLUtil__clinit()
    GLUtil__sv_instance = v
    Return v
    Return 0
End Function
Function GLUtil__clinit%()
    If (GLUtil__sinit <> 0) Then
        Return 0
    EndIf
    GLUtil__sinit = 1
    Object__clinit()
    GLUtil__sv_instance = GLUtil__new_0()
    Return 0
    Return 0
End Function
Function GLUtil__initFields%(this%)
    GLUtil__uset_BYTES_PER_FLOAT(this, 4)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GLUtil__uset_NULL_FLOAT_BUFFER(this, jm_asFloatBuffer_0(ByteBuffer__s_allocateDirect_1__hI(0)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GLUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return GLUtil__initFields(this)
    Return 0
End Function
Function GLUtil__new_0%()
    Local this%
    GLUtil__clinit()
    this = jnew(jcid_GLUtil, jsize_GLUtil)
    GLUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GLUtil__s_getInstance_0%()
    GLUtil__clinit()
    Return GLUtil__sget_instance()
    Return 0
    Return 0
End Function
Function GLUtil__m_makeFloatBuffer3_3__pDDD%(this%, p_p_a%, p_p_b%, p_p_c%)
    Local l_p_a%, l_p_b%, l_p_c%, l_b%, l_buffer%
    l_p_a = p_p_a
    l_p_b = p_p_b
    l_p_c = p_p_c
    l_b = ByteBuffer__s_allocateDirect_1__hI((3 * GLUtil__uget_BYTES_PER_FLOAT(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_order_1__hU(l_b, ByteOrder__s_nativeOrder_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_buffer = jm_asFloatBuffer_0(l_b)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_1__hD(l_buffer, l_p_a)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_1__hD(l_buffer, l_p_b)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_1__hD(l_buffer, l_p_c)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_position_2__hOI__xFloatBuffer_int(this, l_buffer, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_buffer
    Return 0
    Return 0
End Function
Function GLUtil__m_makeFloatBuffer4_4__pDDDD%(this%, p_p_a%, p_p_b%, p_p_c%, p_p_d%)
    Local l_p_a%, l_p_b%, l_p_c%, l_p_d%, l_b%, l_buffer%
    l_p_a = p_p_a
    l_p_b = p_p_b
    l_p_c = p_p_c
    l_p_d = p_p_d
    l_b = ByteBuffer__s_allocateDirect_1__hI((4 * GLUtil__uget_BYTES_PER_FLOAT(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_order_1__hU(l_b, ByteOrder__s_nativeOrder_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_buffer = jm_asFloatBuffer_0(l_b)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_1__hD(l_buffer, l_p_a)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_1__hD(l_buffer, l_p_b)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_1__hD(l_buffer, l_p_c)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_1__hD(l_buffer, l_p_d)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_position_2__hOI__xFloatBuffer_int(this, l_buffer, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_buffer
    Return 0
    Return 0
End Function
Function GLUtil__m_makeFloatBuffer_1__pO%(this%, p_byteBuffer%)
    Local l_byteBuffer%, l_b%, l_buffer%, l_unsigned%, l_v%
    l_byteBuffer = p_byteBuffer
    l_b = ByteBuffer__s_allocateDirect_1__hU((jm_limit_0(l_byteBuffer) * GLUtil__uget_BYTES_PER_FLOAT(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_order_1__hU(l_b, ByteOrder__s_nativeOrder_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_buffer = jm_asFloatBuffer_0(l_b)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_unsigned = 0
    l_v = 0
    While (jm_hasRemaining_0(l_byteBuffer) <> 0)
        l_unsigned = (((jm_get_0(l_byteBuffer)) And 255))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_v = jd((jf((jl2d(l_unsigned))) / jf(1132396544)))
        jm_put_1__hD(l_buffer, l_v)
        If (jexc <> 0) Then
            Exit
        EndIf
    Wend
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_position_2__hOI__xFloatBuffer_int(this, l_buffer, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_buffer
    Return 0
    Return 0
End Function
Function GLUtil__m_position_2__pOI%(this%, p_buffer%, p_newPosition%)
    Local l_buffer%, l_newPosition%
    l_buffer = p_buffer
    l_newPosition = p_newPosition
    Return jm_position_1__hI(l_buffer, l_newPosition)
    Return 0
    Return 0
End Function
Function GLUtil__m_rotateUVs_4__pADDD%(this%, p_uvs%, p_angleDegrees%, p_pivotU%, p_pivotV%)
    Local l_uvs%, l_angleDegrees%, l_pivotU%, l_pivotV%, l_angleRad%, l_cosA%, l_sinA%, l_i%
    Local jfirst_N67646%, l_u%, l_v%, l_du%, l_dv%, l_ru%, l_rv%
    l_uvs = p_uvs
    l_angleDegrees = p_angleDegrees
    l_pivotU = p_pivotU
    l_pivotV = p_pivotV
    l_angleRad = Math__s_toRadians_1(l_angleDegrees)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_cosA = Math__s_cos_1(l_angleRad)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_sinA = Math__s_sin_1(l_angleRad)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_i = 0
    jfirst_N67646 = 1
    Repeat
        If (Not jfirst_N67646) Then
            l_i = (l_i + 2)
        EndIf
        jfirst_N67646 = 0
        If (Not (l_i < jr_alen(l_uvs))) Then
            Exit
        EndIf
        l_u = jr_aget(l_uvs, l_i)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_v = jr_aget(l_uvs, (l_i + 1))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_du = jd((jf(l_u) - jf(l_pivotU)))
        l_dv = jd((jf(l_v) - jf(l_pivotV)))
        l_ru = jd((jf((jd((jf(jd((jf(l_du) * jf(l_cosA)))) - jf(jd((jf(l_dv) * jf(l_sinA)))))))) + jf(l_pivotU)))
        l_rv = jd((jf((jd((jf(jd((jf(l_du) * jf(l_sinA)))) + jf(jd((jf(l_dv) * jf(l_cosA)))))))) + jf(l_pivotV)))
        jr_aset(l_uvs, l_i, l_ru)
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(l_uvs, (l_i + 1), l_rv)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function


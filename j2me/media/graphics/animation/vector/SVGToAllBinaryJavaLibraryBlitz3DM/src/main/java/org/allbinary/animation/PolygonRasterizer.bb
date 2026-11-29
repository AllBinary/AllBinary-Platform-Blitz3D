; jpackage org.allbinary.animation
; jclass PolygonRasterizer extends Object
Global PolygonRasterizer__sinit% = 0
Global PolygonRasterizer__sv_instance% = 0
Function PolygonRasterizer__sget_instance%()
    PolygonRasterizer__clinit()
    Return PolygonRasterizer__sv_instance
    Return 0
End Function
Function PolygonRasterizer__sset_instance%(v%)
    PolygonRasterizer__clinit()
    PolygonRasterizer__sv_instance = v
    Return v
    Return 0
End Function
Function PolygonRasterizer__clinit%()
    If (PolygonRasterizer__sinit <> 0) Then
        Return 0
    EndIf
    PolygonRasterizer__sinit = 1
    Object__clinit()
    PolygonRasterizer__sv_instance = PolygonRasterizer__new_0()
    Return 0
    Return 0
End Function
Function PolygonRasterizer__initFields%(this%)
    Return 0
    Return 0
End Function
Function PolygonRasterizer__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return PolygonRasterizer__initFields(this)
    Return 0
End Function
Function PolygonRasterizer__new_0%()
    Local this%
    PolygonRasterizer__clinit()
    this = jnew(jcid_PolygonRasterizer, jsize_PolygonRasterizer)
    PolygonRasterizer__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PolygonRasterizer__s_getInstance_0%()
    PolygonRasterizer__clinit()
    Return PolygonRasterizer__sget_instance()
    Return 0
    Return 0
End Function
Function PolygonRasterizer__m_getPixelBuffer_6__pSAAAII%(this%, p_svgPath%, p_pathX%, p_pathY%, p_pixelBuffer%, p_width%, p_height%)
    Local l_svgPath%, l_pathX%, l_pathY%, l_pixelBuffer%, l_width%, l_height%, l_pointCount%
    Local l_i%, jfirst_N66157%
    l_svgPath = p_svgPath
    l_pathX = p_pathX
    l_pathY = p_pathY
    l_pixelBuffer = p_pixelBuffer
    l_width = p_width
    l_height = p_height
    l_pointCount = PathParser__s_parsePath_4__hSAAI(l_svgPath, l_pathX, l_pathY, jr_alen(l_pathX))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_i = 0
    jfirst_N66157 = 1
    Repeat
        If (Not jfirst_N66157) Then
            l_i = (l_i + 1)
        EndIf
        jfirst_N66157 = 0
        If (Not (l_i < jr_alen(l_pixelBuffer))) Then
            Exit
        EndIf
        jr_aset(l_pixelBuffer, l_i, $FFFFFFFF)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_fillPolygon_7__hAAIAIII(PolygonRasterizer__s_getInstance_0(), l_pathX, l_pathY, l_pointCount, l_pixelBuffer, l_width, l_height, $FFFF00FF)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_pixelBuffer
    Return 0
    Return 0
End Function
Function PolygonRasterizer__m_fillPolygon_7__pAAIAIII%(this%, p_polyX%, p_polyY%, p_numPoints%, p_buffer%, p_width%, p_height%, p_colorRGB%)
    Local l_polyX%, l_polyY%, l_numPoints%, l_buffer%, l_width%, l_height%, l_colorRGB%, l_fixedPoint%
    Local l_x%, l_y%, l_minY%, l_maxY%, l_i%, jfirst_N66767%, l_scanlineX%, l_scanY%, jfirst_N67285%
    Local l_intersectCount%, jfirst_N67320%, l_next%, l_x1%, l_y1%, l_x2%, l_y2%, l_interX%
    Local jt_0%, jt_1%, jfirst_N67922%, l_j%, jfirst_N67930%, l_temp%, jfirst_N68281%, l_startX%
    Local l_endX%, l_rowOffset%, l_pixelX%, jfirst_N68566%
    l_polyX = p_polyX
    l_polyY = p_polyY
    l_numPoints = p_numPoints
    l_buffer = p_buffer
    l_width = p_width
    l_height = p_height
    l_colorRGB = p_colorRGB
    If (l_numPoints < 3) Then
        Return 0
    EndIf
    l_fixedPoint = FixedPoint__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_x = jr_newArray(l_numPoints)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_y = jr_newArray(l_numPoints)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_minY = l_height
    l_maxY = 0
    l_i = 0
    jfirst_N66767 = 1
    Repeat
        If (Not jfirst_N66767) Then
            l_i = (l_i + 1)
        EndIf
        jfirst_N66767 = 0
        If (Not (l_i < l_numPoints)) Then
            Exit
        EndIf
        jr_aset(l_x, l_i, jm_toInt_1__hI(l_fixedPoint, jr_aget(l_polyX, l_i)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(l_y, l_i, jm_toInt_1__hI(l_fixedPoint, jr_aget(l_polyY, l_i)))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jr_aget(l_y, l_i) < l_minY) Then
            l_minY = jr_aget(l_y, l_i)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (jr_aget(l_y, l_i) > l_maxY) Then
            l_maxY = jr_aget(l_y, l_i)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_minY < 0) Then
        l_minY = 0
    EndIf
    If (l_maxY >= l_height) Then
        l_maxY = (l_height - 1)
    EndIf
    l_scanlineX = jr_newArray(l_numPoints)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_scanY = l_minY
    jfirst_N67285 = 1
    Repeat
        If (Not jfirst_N67285) Then
            l_scanY = (l_scanY + 1)
        EndIf
        jfirst_N67285 = 0
        If (Not (l_scanY <= l_maxY)) Then
            Exit
        EndIf
        l_intersectCount = 0
        l_i = 0
        jfirst_N67320 = 1
        Repeat
            If (Not jfirst_N67320) Then
                l_i = (l_i + 1)
            EndIf
            jfirst_N67320 = 0
            If (Not (l_i < l_numPoints)) Then
                Exit
            EndIf
            l_next = jirem(((l_i + 1)), l_numPoints)
            l_x1 = jr_aget(l_x, l_i)
            l_y1 = jr_aget(l_y, l_i)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_x2 = jr_aget(l_x, l_next)
            l_y2 = jr_aget(l_y, l_next)
            If (jexc <> 0) Then
                Exit
            EndIf
            If ((((l_y1 < l_scanY) And (l_y2 >= l_scanY))) Or (((l_y2 < l_scanY) And (l_y1 >= l_scanY)))) Then
                If (l_y2 <> l_y1) Then
                    l_interX = (l_x1 + jidiv((((l_scanY - l_y1)) * ((l_x2 - l_x1))), ((l_y2 - l_y1))))
                    jt_1 = l_scanlineX
                    jt_0 = l_intersectCount
                    l_intersectCount = l_intersectCount + 1
                    jr_aset(jt_1, jt_0, l_interX)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        l_i = 0
        jfirst_N67922 = 1
        Repeat
            If (Not jfirst_N67922) Then
                l_i = (l_i + 1)
            EndIf
            jfirst_N67922 = 0
            If (Not (l_i < (l_intersectCount - 1))) Then
                Exit
            EndIf
            l_j = (l_i + 1)
            jfirst_N67930 = 1
            Repeat
                If (Not jfirst_N67930) Then
                    l_j = (l_j + 1)
                EndIf
                jfirst_N67930 = 0
                If (Not (l_j < l_intersectCount)) Then
                    Exit
                EndIf
                If (jr_aget(l_scanlineX, l_i) > jr_aget(l_scanlineX, l_j)) Then
                    l_temp = jr_aget(l_scanlineX, l_i)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jr_aset(l_scanlineX, l_i, jr_aget(l_scanlineX, l_j))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jr_aset(l_scanlineX, l_j, l_temp)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
            Forever
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        l_i = 0
        jfirst_N68281 = 1
        Repeat
            If (Not jfirst_N68281) Then
                l_i = (l_i + 2)
            EndIf
            jfirst_N68281 = 0
            If (Not (l_i < l_intersectCount)) Then
                Exit
            EndIf
            If ((l_i + 1) >= l_intersectCount) Then
                Exit
            EndIf
            l_startX = jr_aget(l_scanlineX, l_i)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_endX = jr_aget(l_scanlineX, (l_i + 1))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_startX < 0) Then
                l_startX = 0
            EndIf
            If (l_endX >= l_width) Then
                l_endX = (l_width - 1)
            EndIf
            l_rowOffset = (l_scanY * l_width)
            l_pixelX = l_startX
            jfirst_N68566 = 1
            Repeat
                If (Not jfirst_N68566) Then
                    l_pixelX = (l_pixelX + 1)
                EndIf
                jfirst_N68566 = 0
                If (Not (l_pixelX <= l_endX)) Then
                    Exit
                EndIf
                jr_aset(l_buffer, (l_rowOffset + l_pixelX), l_colorRGB)
                If (jexc <> 0) Then
                    Exit
                EndIf
            Forever
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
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
Function PolygonRasterizer__m_main_1__pA%(this%, p_args%)
    Local l_args%, l_width%, l_height%, l_pathX%, l_pathY%, l_pixelBuffer%, l_svgPath%
    l_args = p_args
    l_width = 100
    l_height = 100
    l_pathX = jr_newArray(200)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_pathY = jr_newArray(200)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_pixelBuffer = jr_newArray((l_width * l_height))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_svgPath = jr_str(jls_5f27d491244b4897)
    jm_getPixelBuffer_6__hSAAAII(PolygonRasterizer__s_getInstance_0(), l_svgPath, l_pathX, l_pathY, l_pixelBuffer, l_width, l_height)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_5f27d491244b4897 "M 32.139812,81.554575 14.450128,74.294372 V 50.000034 25.705697 l 17.73231,-7.268329 C 41.935209,14.439788 49.953112,11.168898 50,11.168723 c 0.04689,-1.74e-4 8.064791,3.270238 17.817562,7.267583 l 17.73231,7.267899 V 50 74.295795 l -17.73231,7.2679 c -9.752771,3.997344 -17.789855,7.264116 -17.860188,7.259492 -0.07033,-0.0046 -8.088235,-3.275499 -17.817562,-7.268612 z"


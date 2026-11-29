; jpackage org.allbinary.logic.visual.media
; jclass MediaDataFactory extends Object
; jfield MediaDataFactory AVI BMP CEL FITS FLI GBR GIF GIH JPG PIX PNG PNM PSD PSP PS SGI SWF TGA TIFF WMF
Global MediaDataFactory__sinit% = 0
Global MediaDataFactory__sv_instance% = 0
Function MediaDataFactory__sget_instance%()
    MediaDataFactory__clinit()
    Return MediaDataFactory__sv_instance
    Return 0
End Function
Function MediaDataFactory__sset_instance%(v%)
    MediaDataFactory__clinit()
    MediaDataFactory__sv_instance = v
    Return v
    Return 0
End Function
Function MediaDataFactory__clinit%()
    If (MediaDataFactory__sinit <> 0) Then
        Return 0
    EndIf
    MediaDataFactory__sinit = 1
    Object__clinit()
    MediaDataFactory__sv_instance = MediaDataFactory__new_0()
    Return 0
    Return 0
End Function
Function MediaDataFactory__initFields%(this%)
    MediaDataFactory__uset_AVI(this, MediaData__new_1(jr_str(jls_3fca379b3f0e322b)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MediaDataFactory__uset_BMP(this, MediaData__new_1(jr_str(jls_96a75bdbf222c58c)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MediaDataFactory__uset_CEL(this, MediaData__new_1(jr_str(jls_42bc352460e9ad5c)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MediaDataFactory__uset_FITS(this, MediaData__new_1(jr_str(jls_7f933095e504aee9)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MediaDataFactory__uset_FLI(this, MediaData__new_1(jr_str(jls_b6928a3facf4a7bd)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MediaDataFactory__uset_GBR(this, MediaData__new_1(jr_str(jls_ec8989f78fab481d)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MediaDataFactory__uset_GIF(this, MediaData__new_1(jr_str(jls_d38252762d3d4fd2)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MediaDataFactory__uset_GIH(this, MediaData__new_1(jr_str(jls_8e2f18a12d769b8b)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MediaDataFactory__uset_JPG(this, MediaData__new_1(jr_str(jls_c36bbd258b7ee694)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MediaDataFactory__uset_PIX(this, MediaData__new_1(jr_str(jls_744b41f0dccd32eb)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MediaDataFactory__uset_PNG(this, MediaData__new_1(jr_str(jls_bff139fa05ac583f)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MediaDataFactory__uset_PNM(this, MediaData__new_1(jr_str(jls_447a1052a85d850a)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MediaDataFactory__uset_PSD(this, MediaData__new_1(jr_str(jls_f6d7022d02ebecf3)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MediaDataFactory__uset_PSP(this, MediaData__new_1(jr_str(jls_95d52d58778762c7)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MediaDataFactory__uset_PS(this, MediaData__new_1(jr_str(jls_8812c36aa5ae336c)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MediaDataFactory__uset_SGI(this, MediaData__new_1(jr_str(jls_b5a54263546a2080)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MediaDataFactory__uset_SWF(this, MediaData__new_1(jr_str(jls_a0dc603e6e626df5)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MediaDataFactory__uset_TGA(this, MediaData__new_1(jr_str(jls_574b636175ba01ef)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MediaDataFactory__uset_TIFF(this, MediaData__new_1(jr_str(jls_ba75e603168423a9)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MediaDataFactory__uset_WMF(this, MediaData__new_1(jr_str(jls_e45e98a6e628ad01)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MediaDataFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return MediaDataFactory__initFields(this)
    Return 0
End Function
Function MediaDataFactory__new_0%()
    Local this%
    MediaDataFactory__clinit()
    this = jnew(jcid_MediaDataFactory, jsize_MediaDataFactory)
    MediaDataFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MediaDataFactory__s_getInstance_0%()
    MediaDataFactory__clinit()
    Return MediaDataFactory__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_3fca379b3f0e322b "avi"
; jstr jls_42bc352460e9ad5c "cel"
; jstr jls_447a1052a85d850a "pnm"
; jstr jls_574b636175ba01ef "tga"
; jstr jls_744b41f0dccd32eb "pix"
; jstr jls_7f933095e504aee9 "fits"
; jstr jls_8812c36aa5ae336c "ps"
; jstr jls_8e2f18a12d769b8b "gih"
; jstr jls_95d52d58778762c7 "psp"
; jstr jls_96a75bdbf222c58c "bmp"
; jstr jls_a0dc603e6e626df5 "swf"
; jstr jls_b5a54263546a2080 "SGI"
; jstr jls_b6928a3facf4a7bd "fli"
; jstr jls_ba75e603168423a9 "tiff"
; jstr jls_bff139fa05ac583f "png"
; jstr jls_c36bbd258b7ee694 "jpg"
; jstr jls_d38252762d3d4fd2 "gif"
; jstr jls_e45e98a6e628ad01 "wmf"
; jstr jls_ec8989f78fab481d "gbr"
; jstr jls_f6d7022d02ebecf3 "psd"


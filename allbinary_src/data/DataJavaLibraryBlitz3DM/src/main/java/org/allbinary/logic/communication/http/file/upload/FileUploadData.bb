; jpackage org.allbinary.logic.communication.http.file.upload
; jclass FileUploadData extends Object
; jfield FileUploadData FILE UPLOAD_TO_FILE_PATH FILE_DATA
Global FileUploadData__sinit% = 0
Global FileUploadData__sv_instance% = 0
Function FileUploadData__sget_instance%()
    FileUploadData__clinit()
    Return FileUploadData__sv_instance
    Return 0
End Function
Function FileUploadData__sset_instance%(v%)
    FileUploadData__clinit()
    FileUploadData__sv_instance = v
    Return v
    Return 0
End Function
Function FileUploadData__clinit%()
    If (FileUploadData__sinit <> 0) Then
        Return 0
    EndIf
    FileUploadData__sinit = 1
    Object__clinit()
    FileUploadData__sv_instance = FileUploadData__new_0()
    Return 0
    Return 0
End Function
Function FileUploadData__initFields%(this%)
    FileUploadData__uset_FILE(this, jr_str(jls_37f1fe173feb80a8))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FileUploadData__uset_UPLOAD_TO_FILE_PATH(this, jr_str(jls_c96cbf9b6ba00af6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FileUploadData__uset_FILE_DATA(this, jr_str(jls_d2f24ec3e09f250a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FileUploadData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return FileUploadData__initFields(this)
    Return 0
End Function
Function FileUploadData__new_0%()
    Local this%
    FileUploadData__clinit()
    this = jnew(jcid_FileUploadData, jsize_FileUploadData)
    FileUploadData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function FileUploadData__s_getInstance_0%()
    FileUploadData__clinit()
    Return FileUploadData__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_37f1fe173feb80a8 "download_file_permissions.xml"
; jstr jls_c96cbf9b6ba00af6 "FILE_UPLOAD_UPLOAD_TO_FILE_PATH"
; jstr jls_d2f24ec3e09f250a "FILE_UPLOAD_FILE_DATA"


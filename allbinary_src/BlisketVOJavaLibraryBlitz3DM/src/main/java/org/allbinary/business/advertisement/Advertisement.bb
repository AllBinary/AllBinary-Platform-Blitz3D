; jpackage org.allbinary.business.advertisement
; jclass Advertisement extends Object implements AdvertisementInterface
; jfield Advertisement artist artistLink title dateAdded directory framedLink rank listPrice ourPrice image product thumbnail displayInBrowserContraintsInterface
Global Advertisement__sinit% = 0
Function Advertisement__clinit%()
    If (Advertisement__sinit <> 0) Then
        Return 0
    EndIf
    Advertisement__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function Advertisement__initFields%(this%)
    Return 0
    Return 0
End Function
Function Advertisement__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Advertisement__initFields(this)
    Advertisement__uset_displayInBrowserContraintsInterface(this, 0)
    Return 0
    Return 0
End Function
Function Advertisement__new_0%()
    Local this%
    Advertisement__clinit()
    this = jnew(jcid_Advertisement, jsize_Advertisement)
    Advertisement__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Advertisement__m_getArtist_0%(this%)
    Return Advertisement__uget_artist(this)
    Return 0
    Return 0
End Function
Function Advertisement__m_setArtist_1__pS%(this%, p_artist%)
    Local l_artist%
    l_artist = p_artist
    Advertisement__uset_artist(this, l_artist)
    Return 0
    Return 0
End Function
Function Advertisement__m_getArtistLink_0%(this%)
    Return Advertisement__uget_artistLink(this)
    Return 0
    Return 0
End Function
Function Advertisement__m_setArtistLink_1__pS%(this%, p_artistLink%)
    Local l_artistLink%
    l_artistLink = p_artistLink
    Advertisement__uset_artistLink(this, l_artistLink)
    Return 0
    Return 0
End Function
Function Advertisement__m_getTitle_0%(this%)
    Return Advertisement__uget_title(this)
    Return 0
    Return 0
End Function
Function Advertisement__m_setTitle_1__pS%(this%, p_title%)
    Local l_title%
    l_title = p_title
    Advertisement__uset_title(this, l_title)
    Return 0
    Return 0
End Function
Function Advertisement__m_getDateAdded_0%(this%)
    Return Advertisement__uget_dateAdded(this)
    Return 0
    Return 0
End Function
Function Advertisement__m_setDateAdded_1__pS%(this%, p_dateAdded%)
    Local l_dateAdded%
    l_dateAdded = p_dateAdded
    Advertisement__uset_dateAdded(this, l_dateAdded)
    Return 0
    Return 0
End Function
Function Advertisement__m_getDirectory_0%(this%)
    Return Advertisement__uget_directory(this)
    Return 0
    Return 0
End Function
Function Advertisement__m_setDirectory_1__pS%(this%, p_directory%)
    Local l_directory%
    l_directory = p_directory
    Advertisement__uset_directory(this, l_directory)
    Return 0
    Return 0
End Function
Function Advertisement__m_getFramedLink_0%(this%)
    Return Advertisement__uget_framedLink(this)
    Return 0
    Return 0
End Function
Function Advertisement__m_setFramedLink_1__pS%(this%, p_framedLink%)
    Local l_framedLink%
    l_framedLink = p_framedLink
    Advertisement__uset_framedLink(this, l_framedLink)
    Return 0
    Return 0
End Function
Function Advertisement__m_getListPrice_0%(this%)
    Return Advertisement__uget_listPrice(this)
    Return 0
    Return 0
End Function
Function Advertisement__m_setListPrice_1__pO%(this%, p_listPrice%)
    Local l_listPrice%
    l_listPrice = p_listPrice
    Advertisement__uset_listPrice(this, l_listPrice)
    Return 0
    Return 0
End Function
Function Advertisement__m_getOurPrice_0%(this%)
    Return Advertisement__uget_ourPrice(this)
    Return 0
    Return 0
End Function
Function Advertisement__m_setOurPrice_1__pO%(this%, p_ourPrice%)
    Local l_ourPrice%
    l_ourPrice = p_ourPrice
    Advertisement__uset_ourPrice(this, l_ourPrice)
    Return 0
    Return 0
End Function
Function Advertisement__m_getRank_0%(this%)
    Return Advertisement__uget_rank(this)
    Return 0
    Return 0
End Function
Function Advertisement__m_setRank_1__pI%(this%, p_rank%)
    Local l_rank%
    l_rank = p_rank
    Advertisement__uset_rank(this, l_rank)
    Return 0
    Return 0
End Function
Function Advertisement__m_getImage_0%(this%)
    Return Advertisement__uget_image(this)
    Return 0
    Return 0
End Function
Function Advertisement__m_setImage_1__pO%(this%, p_image%)
    Local l_image%
    l_image = p_image
    Advertisement__uset_image(this, l_image)
    Return 0
    Return 0
End Function
Function Advertisement__m_getProduct_0%(this%)
    Return Advertisement__uget_product(this)
    Return 0
    Return 0
End Function
Function Advertisement__m_setProduct_1__pO%(this%, p_product%)
    Local l_product%
    l_product = p_product
    Advertisement__uset_product(this, l_product)
    Return 0
    Return 0
End Function
Function Advertisement__m_getThumbnail_0%(this%)
    Return Advertisement__uget_thumbnail(this)
    Return 0
    Return 0
End Function
Function Advertisement__m_setThumbnail_1__pO%(this%, p_thumbnail%)
    Local l_thumbnail%
    l_thumbnail = p_thumbnail
    Advertisement__uset_thumbnail(this, l_thumbnail)
    Return 0
    Return 0
End Function
Function Advertisement__m_getDisplayInBrowserContraintsInterface_0%(this%)
    Return Advertisement__uget_displayInBrowserContraintsInterface(this)
    Return 0
    Return 0
End Function


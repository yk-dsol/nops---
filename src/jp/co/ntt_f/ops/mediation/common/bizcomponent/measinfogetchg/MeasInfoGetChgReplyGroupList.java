package jp.co.ntt_f.ops.mediation.common.bizcomponent.measinfogetchg;

import java.util.ArrayList;

/**
 * <p>[概 要] 計測内容繰り返し部のリストを表現する電文項目です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.3.1</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 長野 初美
 */
public class MeasInfoGetChgReplyGroupList extends ArrayList {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MeasInfoGetChgReplyGroupList.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MeasInfoGetChgReplyGroupList() {
    }

    /**
     * <p>[概 要] 指定された要素をリストの末尾に追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param group リストに追加される要素
     * @return true
     */
    public boolean add(MeasInfoGetChgReplyGroup group) {
        return super.add(group);
    }

}

/*
 * $Log: MeasInfoGetChgReplyGroupList.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

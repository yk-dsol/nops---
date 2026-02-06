package jp.co.ntt_f.ops.message.cs.common;

import java.util.List;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 区域情報インターフェイスです。</p>
 * <p>[詳 細] IBusinessObjectを継承してます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大藪 有理
 */
public interface IBilInfoBO extends IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IBilInfoBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] ビルIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルID
     */
    String getBillId();

    /**
     * <p>[概 要] 設備情報リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備情報リスト
     */
    List getDetailList();

    /**
     * <p>[概 要] 設備情報リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDetailList 設備情報リスト
     */
     void setDetailList(List newDetailList);

     /**
      * <p>[概 要] 設備情報リストに設備情報を追加します。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @param bo 設備情報
      */
     void addDetailList(IBusinessObject bo);
}

/*
 * $Log: IBilInfoBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
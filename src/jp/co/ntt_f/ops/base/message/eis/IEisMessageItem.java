package jp.co.ntt_f.ops.base.message.eis;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 電文項目を記述するためのインターフェースです。</p>
 * <p>[詳 細] サーバ・EIS 間通信機能で使用される電文内の電文項目を記述するための
 *            インターフェースです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 重井 真
 */
public interface IEisMessageItem extends IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IEisMessageItem.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] 入力ストリームの内容からインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] static メソッドではないファクトリメソッドです。
     *            実装する際は、this 参照を返してはならない点に注意して下さい。</p>
     * @param in 入力ストリーム
     * @return このインターフェースを実装したクラスの新しいインスタンス
     */
    IEisMessageItem createItem(ByteArrayInputStream in);

    /**
     * <p>[概 要] 出力ストリームへ電文項目の内容を出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param out 出力ストリーム
     */
    void writeItem(ByteArrayOutputStream out);

}

/*
 * $Log: IEisMessageItem.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

package net.wind.service;

import java.sql.SQLException;
import java.util.List;
import java.util.Set;

/**
 *定义数据库的数据层操作标准
 * @author Chris Winston
 * @param <K> 要进行业务操作的数据表的主键类型
 * @param <V> 要进行业务操作的VO类型
 */
public interface Service<K,V> {
    /**
     * 添加包装进VO中的成员
     * @param vo 包含了要增加成员的信息
     * @return 如果成员添加成功返回true,否则返回false
     * @throws Exception 数据层抛出的异常
     */
    boolean add(V vo) throws Exception;

    /**
     * 成员的修改操作,修改vo中的指定编号成员
     * @param vo 包含了要修改成员的信息
     * @return 成员修改成功返回true,否则返回false
     * @throws Exception 数据层抛出的异常
     */
    boolean update(V vo) throws Exception;

    /**
     * 成员的删除操作,删除vo中的指定编号成员
     * @param ids 批量删除指定编号的成员
     * @return 删除的成员数
     * @throws Exception 数据层抛出的异常
     */
    int delete(Set<K> ids) throws Exception;

    /**
     * 根据编号查询出指定成员的完整信息,并且将成员信息填充到VO类对象之中
     * @param id 要查询的行编号
     * @return 如果查询到则将类容以VO对象的形式返回,否则返回null
     * @throws Exception 数据层抛出的异常
     */
    V get(K id) throws Exception;

    /**
     * 查询所有成员的信息,每个成员通过VO类包装,而后通过List保存多个返回结果
     * @return 返回经VO包装的指定编号的成员,若没有则返回null
     * @throws Exception 数据层抛出的异常
     */
    List<V> list() throws Exception;

    /**
     * 分页进行成员的模糊查询操作,每个成员通过VO类包装,而后通过List保存多个返回结果
     * @param column 要模糊查询的成员
     * @param keyWord 要进行查询的关键字
     * @param currentPage 当前所在页
     * @param lineSize 每页显示的成员数
     * @return 全部的查询成员,如果没有数据返回则集合长度为0
     * @throws Exception 数据层抛出的异常
     */
    List<V> listSplit(String column,String keyWord,Integer currentPage,Integer lineSize) throws Exception;

    /**
     * 统计符合要求的成员数
     * @param column 要进行模糊查询的成员属性
     * @param keyWord 要进行查询的关键字
     * @return 返回统计结果,如果没有成员满足,则返回的类容为0
     * @throws Exception 数据层抛出的异常
     */
    Integer getAllCount(String column,String keyWord) throws Exception;

    /**
     * 刷新成员表库
     * @throws Exception 连接提供和上个连接关闭抛出的异常
     */
    void fresh() throws Exception;

    /**
     * 关闭服务
     * @throws Exception 关闭连接抛出的异常
     */
    void close() throws Exception;

}
